package barberflow.cliente.dados

import barberflow.cliente.dados.api.dto.MarcacaoDto
import barberflow.cliente.dados.local.MarcacaoLocal
import barberflow.cliente.tarefas.paraEpochMillis
import com.google.gson.Gson

/** Barbearia a usar: a fixa do APK ou a que o cliente escolheu (null se ainda não escolheu). */
fun slugEfetivo(slugFixo: String, slugGuardado: String?): String? =
    slugFixo.trim().ifEmpty { null } ?: slugGuardado?.trim()?.ifEmpty { null }

/** Pode cancelar ou remarcar se faltarem pelo menos `horas` (o servidor volta a confirmar). */
fun podeAlterar(estado: String, inicio: String, agora: String, horas: Int): Boolean {
    if (estado != "confirmada") return false
    return try {
        paraEpochMillis(inicio) - paraEpochMillis(agora) >= horas * 3_600_000L
    } catch (_: Exception) {
        false
    }
}

/** Remarcar precisa também do serviço e do barbeiro (marcações antigas só os têm depois de sincronizar). */
fun podeRemarcar(m: MarcacaoLocal, agora: String, horas: Int): Boolean =
    podeAlterar(m.estado, m.inicio, agora, horas) && m.servicoId != null && m.barbeiroId != null

/** O servidor tem outro horário ou outro barbeiro (ex.: a resposta do remarcar perdeu-se na rede). */
fun horarioMudou(local: MarcacaoLocal, remoto: MarcacaoDto): Boolean =
    local.inicio != remoto.inicio || local.fim != remoto.fim || local.barbeiroNome != remoto.barbeiroNome

/** Só uma marcação confirmada mantém o lembrete; cancelada/concluída/expirada já não precisam dele. */
fun lembreteDeveSerCancelado(estado: String): Boolean = estado != "confirmada"

/** Marcação confirmada a partir do resumo guardado; null se o resumo não existir. */
fun resumoConfirmado(json: String?, token: String): MarcacaoLocal? {
    if (json.isNullOrBlank()) return null
    return try {
        Gson().fromJson(json, MarcacaoLocal::class.java)?.copy(token = token, estado = "confirmada")
    } catch (_: Exception) {
        null
    }
}

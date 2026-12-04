package barberflow.cliente.ui

import android.content.Context
import androidx.annotation.StringRes
import androidx.fragment.app.Fragment
import barberflow.cliente.R
import barberflow.cliente.dados.Resultado

// Mensagens de erro na língua do telemóvel.

/** Erros da própria app (sem internet, servidor em baixo…): vêm sempre dos strings.xml. */
private val ERROS_DA_APP = setOf("sem_internet", "sem_barbearia", "sem_ligacao", "resposta_invalida")

/** Texto de cada código de erro (os da API são os do campo "codigo" do JSON de erro). */
@StringRes
fun recursoErro(codigo: String?): Int? = when (codigo) {
    "sem_internet" -> R.string.erro_sem_internet
    "sem_barbearia" -> R.string.erro_sem_barbearia
    "sem_ligacao" -> R.string.erro_sem_ligacao
    "resposta_invalida" -> R.string.erro_resposta_invalida
    "erro_interno" -> R.string.erro_generico
    "barbearia_nao_encontrada" -> R.string.erro_api_barbearia_nao_encontrada
    "marcacao_nao_encontrada" -> R.string.erro_api_marcacao_nao_encontrada
    "barbeiro_nao_encontrado" -> R.string.erro_api_barbeiro_nao_encontrado
    "servico_nao_encontrado" -> R.string.erro_api_servico_nao_encontrado
    "token_invalido" -> R.string.erro_api_token_invalido
    "estado_invalido" -> R.string.erro_api_estado_invalido
    "ja_confirmada" -> R.string.erro_api_ja_confirmada
    "limite_marcacoes" -> R.string.erro_api_limite_marcacoes
    "slot_ocupado" -> R.string.erro_api_slot_ocupado
    "expirada" -> R.string.erro_api_expirada
    "codigo_errado" -> R.string.erro_api_codigo_errado
    "codigo_invalido" -> R.string.erro_api_codigo_invalido
    "dados_invalidos" -> R.string.erro_api_dados_invalidos
    "data_invalida" -> R.string.erro_api_data_invalida
    "sem_email" -> R.string.erro_api_sem_email
    "limite_reenvios" -> R.string.erro_api_limite_reenvios
    "fora_do_prazo" -> R.string.erro_api_fora_do_prazo
    "parametros_invalidos", "json_invalido" -> R.string.erro_api_parametros_invalidos
    else -> null
}

/** Em português a mensagem do servidor é a mais completa (ex.: diz quantas horas faltam); noutra língua traduz-se. */
fun usarMensagemDoServidor(idioma: String, codigo: String?): Boolean = idioma == "pt" && codigo !in ERROS_DA_APP

/** O texto a mostrar ao cliente para este erro. */
fun Context.textoErro(erro: Resultado.Erro): String {
    val idioma = resources.configuration.locales[0].language
    if (usarMensagemDoServidor(idioma, erro.codigo)) return erro.mensagem
    return getString(recursoErro(erro.codigo) ?: R.string.erro_generico)
}

fun Fragment.mostrarErro(erro: Resultado.Erro, tentar: (() -> Unit)? = null) {
    val ctx = context ?: return
    mostrarErro(ctx.textoErro(erro), tentar)
}

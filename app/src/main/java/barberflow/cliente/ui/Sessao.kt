package barberflow.cliente.ui

import android.content.Context
import barberflow.cliente.R
import barberflow.cliente.dados.Repositorio
import barberflow.cliente.tarefas.Agendador
import barberflow.cliente.tarefas.Eventos
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

/** Pergunta se quer terminar a sessão e, se sim, apaga os dados do cliente deste dispositivo. */
fun confirmarTerminarSessao(ctx: Context) {
    MaterialAlertDialogBuilder(ctx)
        .setTitle(R.string.sessao_confirmar_titulo)
        .setMessage(R.string.sessao_confirmar_texto)
        .setPositiveButton(R.string.sessao_terminar) { _, _ -> terminarSessao(ctx.applicationContext) }
        .setNegativeButton(R.string.cancelar, null)
        .show()
}

/** Corre no scope da app: mudar de ecrã a meio não deixa a sessão meio terminada. */
private fun terminarSessao(app: Context) {
    Repositorio.escopo.launch {
        Agendador.aoTerminarSessao(app)
        Repositorio.dao.apagarTodas()
        Repositorio.prefs.limparCliente()
        Repositorio.prefs.limparPendente()
        Eventos.emitir(app, Eventos.SESSAO)   // os ecrãs abertos atualizam-se sozinhos
    }
}

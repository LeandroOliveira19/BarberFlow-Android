package barberflow.cliente.ui

import barberflow.cliente.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Mensagens de erro em PT e EN: erros da app vêm sempre dos strings.xml; os do servidor traduzem-se pelo código. */
class ErrosUiTest {
    @Test fun em_portugues_usa_a_mensagem_do_servidor() {
        assertTrue(usarMensagemDoServidor("pt", "slot_ocupado"))
        assertTrue(usarMensagemDoServidor("pt", "fora_do_prazo"))
    }

    @Test fun noutra_lingua_traduz_pelo_codigo() {
        assertFalse(usarMensagemDoServidor("en", "slot_ocupado"))
        assertFalse(usarMensagemDoServidor("fr", "codigo_errado"))
    }

    @Test fun erros_da_app_usam_sempre_os_strings() {
        for (codigo in listOf("sem_internet", "sem_ligacao", "resposta_invalida", "sem_barbearia")) {
            assertFalse(codigo, usarMensagemDoServidor("pt", codigo))
        }
    }

    @Test fun cada_codigo_tem_o_seu_texto() {
        assertEquals(R.string.erro_sem_internet, recursoErro("sem_internet"))
        assertEquals(R.string.erro_api_slot_ocupado, recursoErro("slot_ocupado"))
        assertEquals(R.string.erro_api_codigo_errado, recursoErro("codigo_errado"))
        assertEquals(R.string.erro_api_fora_do_prazo, recursoErro("fora_do_prazo"))
    }

    @Test fun codigo_desconhecido_ou_sem_codigo_nao_tem_texto() {
        assertNull(recursoErro("inventado"))
        assertNull(recursoErro(null))
    }
}

package pt.uptomar.dam2026.perdidosachados.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import pt.uptomar.dam2026.perdidosachados.ui.fragment.ContaFragment
import pt.uptomar.dam2026.perdidosachados.ui.fragment.ListaObjetosFragment
import pt.uptomar.dam2026.perdidosachados.ui.fragment.SobreFragment

/**
 * Indica ao ViewPager2 que fragmento mostrar em cada separador do ecrã inicial.
 */
class MainPagerAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {

    /** Posição de cada separador no ViewPager2 e número total de separadores. */
    companion object {
        const val PAGINA_OBJETOS = 0  // separador Objetos
        const val PAGINA_MEUS = 1  // separador Os meus
        const val PAGINA_CONTA = 2  // separador Conta
        const val PAGINA_SOBRE = 3  // separador Sobre
        private const val TOTAL_PAGINAS = 4  // número de separadores
    }

    /** Cria o fragmento de cada separador, de acordo com a posição. */
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            PAGINA_OBJETOS -> ListaObjetosFragment.novaInstancia(false)
            PAGINA_MEUS -> ListaObjetosFragment.novaInstancia(true)
            PAGINA_CONTA -> ContaFragment()
            else -> SobreFragment()
        }
    }

    /** Número total de separadores. */
    override fun getItemCount(): Int = TOTAL_PAGINAS
}

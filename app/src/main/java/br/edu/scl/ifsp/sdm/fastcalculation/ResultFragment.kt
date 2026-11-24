package br.edu.scl.ifsp.sdm.fastcalculation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import br.edu.scl.ifsp.sdm.fastcalculation.Extras.EXTRA_POINTS
import br.edu.scl.ifsp.sdm.fastcalculation.Extras.EXTRA_SETTINGS
import br.edu.scl.ifsp.sdm.fastcalculation.databinding.FragmentResultBinding

class ResultFragment : Fragment() {
    private lateinit var fragmentResultBinding: FragmentResultBinding

    private lateinit var settings: Settings
    private var points: Float = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            settings = it.getParcelable(EXTRA_SETTINGS) ?: Settings()
            points = it.getFloat(EXTRA_POINTS, 0f)
        }
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        fragmentResultBinding = FragmentResultBinding.inflate(inflater, container, false)

        fragmentResultBinding.apply {
            roundTv.text = getString(R.string.points)
            "%.1f".format(points).also {
                questionTv.text = it
            }
            restartBt.setOnClickListener {
                (context as? OnPlayGame)?.onPlayGame()
            }
        }

        return fragmentResultBinding.root
    }

    override fun onPrepareOptionsMenu(menu: Menu) {
        super.onPrepareOptionsMenu(menu)
        menu.findItem(R.id.restartGameMi)?.isVisible = false
    }

    companion object {
        @JvmStatic
        fun newInstance(points: Float, settings: Settings) =
            ResultFragment().apply {
                arguments = Bundle().apply {
                    putFloat(EXTRA_POINTS, points)
                    putParcelable(EXTRA_SETTINGS, settings)
                }
            }
    }
}
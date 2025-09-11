package br.edu.ifsp.scl.fastcalculation

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.scl.ifsp.sdm.fastcalculation.R

class GameActivity : AppCompatActivity() {
    private val activityGameBinding.inflate(layout)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(activityGamesBinding.root)

        setSupportActionBar(activityGameBinding.gameTbIn.gameTb)
        supportActionBar?.apply{
            title = getString(R.string.app_name)
            subtitle = getString(R.string.game
        }

        settings = intent.getParcelableExtra(EXTRA_SETTINGS) ?: Settings()
        Toast.makeText(context:this, settings.toString(), Toast.LENGTH_SHORT).show()


        override fun onCreateOptionsMenu(menu: Menu?): Boolean{
            menuInflater.inflate(R.menu_game, menu)
            return true
        }

        override fun onOptionsItemSelected(item: MenuItem): Boolean{
            return when(item.itemId){
                R.id.reastartGameMi -> {
                    true
                }
                R.id.exitMi -> {
                    finish()
                    true
                }
                else -> { false }
            }
        }

    }
}
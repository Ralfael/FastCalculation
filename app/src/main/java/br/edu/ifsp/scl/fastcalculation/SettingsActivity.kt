package br.edu.ifsp.scl.fastcalculation

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import br.edu.ifsp.scl.fastcalculation.databinding.ActivityMainBinding

class SettingsActivity : AppCompatActivity() {
    private val activitySettings: ActivitySettingsBinding by lazy{
        ActivitySettingsBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(activitySettingsBinding.root)

        setSupportActionBar(activitySettingsBinding.gameTbIn.gameTb)
        supportActionBar?.title = getString(R.string.app_name)
        supportActionBar?.subtitle = getString(R.string.settings)

        activitySettingsBinding.apply{
            letsGoBt.setOnClickListener{
                val settings = settings(
                    playerNameEt.text.toString(),
                    (roundsSp.selectedview as TextView).text.toString().toInt(),
                    roundIntervalRg.run{this:RadioGroup
                        findViewById<RadioButton>(checkedRadioButtonId).text.toString().toLong() * 1000L

                    }
                )
                val gameActivityIntent = Intent(this@SettingsActivity, GameActivity::class.java)
                gameActivityIntent.putExtra("EXTRA_SETTINGS", settings)
                startActivity(gameActivityIntent)
                finish()
            }
        }


    }


    }
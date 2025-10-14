package edu.temple.dicethrow

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import kotlin.random.Random

class DieFragment : Fragment() {

    val DIESIDE = "sidenumber"
    val ROLLEDNUMKEY = "rolled"
    lateinit var dieTextView: TextView

    var dieSides: Int = 6
    var rolledNumber: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        savedInstanceState?.let{
            it.getInt(ROLLEDNUMKEY).run{
                rolledNumber = this
            }
        }

        arguments?.let {
            it.getInt(DIESIDE).run {
                dieSides = this
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_die, container, false).apply {
            dieTextView = findViewById(R.id.dieTextView)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if(rolledNumber == 0) rollDie()
        else updateText(rolledNumber)
    }

    fun rollDie() {
        rolledNumber = Random.nextInt(dieSides)+1
        updateText(rolledNumber)
    }

    private fun updateText(value: Int){
        dieTextView.text = value.toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(ROLLEDNUMKEY,rolledNumber)
    }
    companion object {
        fun newInstance(sides: Int) = DieFragment().apply{
            arguments = Bundle().apply{
                putInt(DIESIDE,sides)
            }
        }
    }
}
package com.github.razir.progressexample

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LifecycleOwner
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.github.razir.progressbutton.attachTextChangeAnimator
import com.github.razir.progressbutton.bindProgressButton
import com.github.razir.progressbutton.cleanUpDrawable
import com.github.razir.progressbutton.showProgress
import com.github.razir.progressexample.databinding.ActivityRvBinding
import com.github.razir.progressexample.databinding.ItemButtonBinding

class RecyclerViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRvBinding

    companion object {
        fun getStartIntent(context: Context): Intent {
            return Intent(context, RecyclerViewActivity::class.java)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRvBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rv.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = ButtonsAdapter(this@RecyclerViewActivity)
        }
    }
}

class ButtonsAdapter(private val lifecycleOwner: LifecycleOwner) : RecyclerView.Adapter<ButtonsAdapter.Holder>() {

    var inProgress = mutableSetOf<Int>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemButtonBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding, lifecycleOwner, inProgress)
    }

    override fun getItemCount() = 100

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.bind(position)
    }

    class Holder(
        private val binding: ItemButtonBinding,
        private val lifecycleOwner: LifecycleOwner,
        private val inProgress: MutableSet<Int>
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.buttonProgress.attachTextChangeAnimator()
            lifecycleOwner.bindProgressButton(binding.buttonProgress)
            binding.buttonProgress.setOnClickListener {
                inProgress.add(adapterPosition)
                binding.buttonProgress.showProgress {
                    progressColor = Color.WHITE
                }
            }
        }

        fun bind(position: Int) {
            binding.number.text = "position #$position"
            binding.buttonProgress.cleanUpDrawable()
            if (!inProgress.contains(position)) {
                binding.buttonProgress.setText(R.string.submit)
            } else {
                binding.buttonProgress.showProgress {
                    progressColor = Color.WHITE
                }
            }
        }
    }
}

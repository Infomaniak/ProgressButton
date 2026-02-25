package com.github.razir.progressexample

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.github.razir.progressbutton.*
import com.github.razir.progressexample.databinding.ActivityProgressButtonsBinding

class ProgressButtonsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProgressButtonsBinding

    companion object {
        fun getStartIntent(context: Context): Intent {
            return Intent(context, ProgressButtonsActivity::class.java)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProgressButtonsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bindProgressButton(binding.buttonProgressRightText)
        bindProgressButton(binding.buttonProgressLeftText)
        bindProgressButton(binding.buttonProgressCenter)
        bindProgressButton(binding.buttonProgressCustomStyle)

        binding.buttonProgressRightText.attachTextChangeAnimator()
        binding.buttonProgressLeftText.attachTextChangeAnimator()
        binding.buttonProgressCustomStyle.attachTextChangeAnimator()
        binding.buttonProgressCenter.attachTextChangeAnimator {
            fadeInMills = 300
            fadeOutMills = 300
        }

        binding.buttonProgressRightText.setOnClickListener {
            showProgressRight(binding.buttonProgressRightText)
        }
        binding.buttonProgressLeftText.setOnClickListener {
            showProgressLeft(binding.buttonProgressLeftText)
        }
        binding.buttonProgressCenter.setOnClickListener {
            showProgressCenter(binding.buttonProgressCenter)
        }
        binding.buttonProgressCustomStyle.setOnClickListener {
            showProgressCustom(binding.buttonProgressCustomStyle)
        }
    }

    private fun showProgressRight(button: Button) {
        button.showProgress {
            buttonTextRes = R.string.loading
            progressColor = Color.WHITE
        }
        button.isEnabled = false
        Handler().postDelayed({
            button.isEnabled = true
            button.hideProgress(R.string.progressRight)
        }, 3000)
    }

    private fun showProgressLeft(button: Button) {
        button.showProgress {
            buttonTextRes = R.string.loading
            progressColor = Color.WHITE
            gravity = DrawableButton.GRAVITY_TEXT_START
        }

        button.isEnabled = false
        Handler().postDelayed({
            button.isEnabled = true
            button.hideProgress(R.string.progressLeft)
        }, 3000)
    }

    private fun showProgressCenter(button: Button) {
        button.showProgress {
            progressColor = Color.WHITE
            gravity = DrawableButton.GRAVITY_CENTER
        }

        button.isEnabled = false
        Handler().postDelayed({
            button.isEnabled = true
            button.hideProgress(R.string.progressCenter)
        }, 3000)
    }

    private fun showProgressCustom(button: Button) {
        button.showProgress {
            buttonTextRes = R.string.loading
            progressColors = intArrayOf(Color.WHITE, Color.MAGENTA, Color.GREEN)
            gravity = DrawableButton.GRAVITY_TEXT_END
            progressRadiusRes = R.dimen.progressRadius
            progressStrokeRes = R.dimen.progressStroke
            textMarginRes = R.dimen.textMarginStyled
        }
        button.isEnabled = false
        Handler().postDelayed({
            button.isEnabled = true
            button.hideProgress(R.string.progressCustomStyle)
        }, 5000)
    }
}

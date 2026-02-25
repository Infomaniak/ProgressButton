package com.github.razir.progressbutton

import android.content.Context
import android.graphics.Rect
import android.text.SpannableString
import android.text.Spanned
import android.text.TextUtils
import android.text.method.TransformationMethod
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.os.ConfigurationCompat
import java.util.*

class AllCapsSpannedTransformationMethod(context: Context) : TransformationMethod {


    private val locale: Locale =  ConfigurationCompat.getLocales(context.resources.configuration).get(0) ?: Locale.getDefault()

    override fun getTransformation(source: CharSequence?, view: View): CharSequence? {
        if (source == null) {
            return null
        }
        val upperCaseText = source.toString().uppercase(locale)
        if (source is Spanned) {
            val spannable = SpannableString(upperCaseText)
            TextUtils.copySpansFrom(source, 0, source.length, null, spannable, 0)
            return spannable
        } else {
            return upperCaseText
        }
    }

    override fun onFocusChanged(
        view: View, sourceText: CharSequence, focused: Boolean, direction: Int,
        previouslyFocusedRect: Rect?
    ) {
    }

}

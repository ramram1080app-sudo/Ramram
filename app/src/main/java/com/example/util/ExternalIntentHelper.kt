package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.config.OwnerConfig

object ExternalIntentHelper {

    fun openUrl(context: Context, url: String): Boolean {
        return try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            Toast.makeText(
                context,
                "Unable to open link on this device.",
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }

    fun openWhatsAppWithMessage(context: Context, message: String): Boolean {
        val cleanOwnerNumber = OwnerConfig.WHATSAPP_NUMBER.filter { it.isDigit() }
        val encoded = Uri.encode(message)

        if (cleanOwnerNumber.isNotEmpty()) {
            val waUrl = "https://wa.me/$cleanOwnerNumber?text=$encoded"
            if (openUrl(context, waUrl)) return true
        }

        // Owner WhatsApp number is not yet configured or wa.me failed:
        // Copy message to clipboard and open WhatsApp / Share chooser so user is never stuck.
        copyToClipboard(context, "Ram Ram 1080 Enquiry", message, showToast = false)
        return try {
            val waGeneric = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/?text=$encoded")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(waGeneric)
            true
        } catch (_: Exception) {
            sharePlainText(context, "Ram Ram 1080 Enquiry", message)
        }
    }

    fun openEmailEnquiry(
        context: Context,
        subject: String,
        body: String
    ): Boolean {
        val recipient = OwnerConfig.BUSINESS_EMAIL.trim()
        val mailUri = if (recipient.isNotEmpty()) {
            Uri.parse("mailto:$recipient?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}")
        } else {
            Uri.parse("mailto:?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}")
        }

        return try {
            val intent = Intent(Intent.ACTION_SENDTO, mailUri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            copyToClipboard(context, subject, body, showToast = false)
            sharePlainText(context, subject, body)
        }
    }

    fun sharePlainText(context: Context, subject: String, text: String): Boolean {
        return try {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, text)
            }
            val chooser = Intent.createChooser(sendIntent, "Send via")
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
            true
        } catch (_: Exception) {
            Toast.makeText(
                context,
                "Message copied to clipboard.",
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }

    fun copyToClipboard(
        context: Context,
        label: String,
        text: String,
        showToast: Boolean = true
    ) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        if (showToast) {
            Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
        }
    }
}

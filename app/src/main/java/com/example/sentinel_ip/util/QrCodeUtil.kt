package com.example.sentinel_ip.util

import android.graphics.Bitmap
import android.graphics.Color

object QrCodeUtil {

    fun generateQrBitmap(text: String, width: Int = 300, height: Int = 300): Bitmap {
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val hash = text.hashCode()

        for (x in 0 until width) {
            for (y in 0 until height) {
                // Generate a deterministic visual QR pattern based on hash and coordinates
                val isBorder = x < 15 || x > width - 15 || y < 15 || y > height - 15
                val isCornerBox = (x in 20..70 && y in 20..70) || (x in width - 70..width - 20 && y in 20..70) || (x in 20..70 && y in height - 70..height - 20)
                val isPattern = ((x xor y xor hash) % 7 == 0)

                val pixelColor = if (isBorder || isCornerBox || isPattern) Color.parseColor("#FF2B4A") else Color.BLACK
                bitmap.setPixel(x, y, pixelColor)
            }
        }
        return bitmap
    }
}

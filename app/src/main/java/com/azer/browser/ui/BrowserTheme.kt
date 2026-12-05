
package com.azer.browser.ui

import android.content.Context
import android.graphics.Color

object BrowserTheme {

    data class Palette(
        val background: Int,
        val surface: Int,
        val primary: Int,
        val text: Int,
        val secondaryText: Int,
        val divider: Int
    )

    private val dayThemes = listOf(
        Palette(Color.rgb(235,245,250), Color.rgb(210,230,240), Color.rgb(0,120,180), Color.BLACK, Color.DKGRAY, Color.LTGRAY),
        Palette(Color.rgb(235,248,240), Color.rgb(205,235,215), Color.rgb(0,130,85), Color.BLACK, Color.DKGRAY, Color.LTGRAY),
        Palette(Color.rgb(245,238,255), Color.rgb(225,210,245), Color.rgb(115,65,175), Color.BLACK, Color.DKGRAY, Color.LTGRAY),
        Palette(Color.rgb(235,235,235), Color.rgb(205,205,205), Color.rgb(75,75,75), Color.BLACK, Color.DKGRAY, Color.LTGRAY),
        Palette(Color.rgb(255,240,225), Color.rgb(250,215,185), Color.rgb(210,95,35), Color.BLACK, Color.DKGRAY, Color.LTGRAY),
        Palette(Color.rgb(248,240,220), Color.rgb(230,215,185), Color.rgb(125,85,45), Color.BLACK, Color.DKGRAY, Color.LTGRAY)
    )

    private val nightThemes = listOf(
        Palette(Color.rgb(12,25,38), Color.rgb(25,45,65), Color.rgb(30,160,220), Color.WHITE, Color.LTGRAY, Color.rgb(55,70,85)),
        Palette(Color.rgb(12,30,24), Color.rgb(25,50,38), Color.rgb(25,170,110), Color.WHITE, Color.LTGRAY, Color.rgb(55,75,65)),
        Palette(Color.rgb(27,18,40), Color.rgb(45,30,65), Color.rgb(165,110,230), Color.WHITE, Color.LTGRAY, Color.rgb(75,60,90)),
        Palette(Color.rgb(20,20,20), Color.rgb(40,40,40), Color.rgb(150,150,150), Color.WHITE, Color.LTGRAY, Color.rgb(75,75,75)),
        Palette(Color.rgb(40,22,15), Color.rgb(65,38,25), Color.rgb(240,125,65), Color.WHITE, Color.LTGRAY, Color.rgb(90,60,45)),
        Palette(Color.rgb(35,30,22), Color.rgb(60,50,35), Color.rgb(190,145,85), Color.WHITE, Color.LTGRAY, Color.rgb(85,70,50))
    )

    val themeNames = listOf(
        "Okyanus Mavisi",
        "Zümrüt Yeşili",
        "Mor Gece",
        "Koyu Gri",
        "Gün Batımı",
        "Krem ve Kahverengi"
    )

    var selectedTheme = 0
        private set

    var nightMode = false
        private set

    var background = dayThemes[0].background
        private set

    var surface = dayThemes[0].surface
        private set

    var primary = dayThemes[0].primary
        private set

    var text = dayThemes[0].text
        private set

    var secondaryText = dayThemes[0].secondaryText
        private set

    var divider = dayThemes[0].divider
        private set

    fun load(context: Context) {
        val prefs = context.getSharedPreferences("azer_theme", Context.MODE_PRIVATE)
        selectedTheme = prefs.getInt("theme", 0).coerceIn(0, 5)
        nightMode = prefs.getBoolean("night", false)
        apply()
    }

    fun setTheme(context: Context, index: Int) {
        selectedTheme = index.coerceIn(0, 5)
        save(context)
        apply()
    }

    fun setNightMode(context: Context, enabled: Boolean) {
        nightMode = enabled
        save(context)
        apply()
    }

    private fun save(context: Context) {
        context.getSharedPreferences("azer_theme", Context.MODE_PRIVATE)
            .edit()
            .putInt("theme", selectedTheme)
            .putBoolean("night", nightMode)
            .apply()
    }

    private fun apply() {
        val palette = if (nightMode) {
            nightThemes[selectedTheme]
        } else {
            dayThemes[selectedTheme]
        }

        background = palette.background
        surface = palette.surface
        primary = palette.primary
        text = palette.text
        secondaryText = palette.secondaryText
        divider = palette.divider
    }
}

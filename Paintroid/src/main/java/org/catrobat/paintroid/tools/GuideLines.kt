package org.catrobat.paintroid.tools

import android.graphics.PointF
import kotlin.math.abs

/**
 * Líneas guía (una horizontal y una vertical) en coordenadas del lienzo.
 * Solo se dibujan sobre la pantalla (DrawingSurface); nunca se dibujan en los
 * bitmaps de las capas, así que jamás aparecen al exportar o guardar.
 */
object GuideLines {
    @Volatile
    var horizontalY: Float? = null

    @Volatile
    var verticalX: Float? = null

    enum class Guide { HORIZONTAL, VERTICAL }

    fun clear() {
        horizontalY = null
        verticalX = null
    }

    /** Devuelve la línea guía cercana al punto (dentro de [margin]) o null. */
    fun guideNear(point: PointF, margin: Float): Guide? {
        val v = verticalX
        if (v != null && abs(point.x - v) <= margin) return Guide.VERTICAL
        val h = horizontalY
        if (h != null && abs(point.y - h) <= margin) return Guide.HORIZONTAL
        return null
    }

    fun move(guide: Guide, point: PointF, workspaceWidth: Int, workspaceHeight: Int) {
        when (guide) {
            Guide.VERTICAL -> verticalX = point.x.coerceIn(0f, workspaceWidth.toFloat())
            Guide.HORIZONTAL -> horizontalY = point.y.coerceIn(0f, workspaceHeight.toFloat())
        }
    }
}

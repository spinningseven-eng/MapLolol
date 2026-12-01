package com.example.maplol

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.geometry.Polyline
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.InputListener
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.map.PlacemarkMapObject
import com.yandex.mapkit.map.PolylineMapObject
import com.yandex.mapkit.mapview.MapView
import kotlin.math.sqrt

/**
 * Управляет картой: поиск, маркеры и треугольник по последним трём точкам.
 */
class TriangleController(context: Context) {

    val mapView = MapView(context)
    private val map = mapView.mapWindow.map
    private val search = AddressSearch()

    private val points = mutableListOf<Point>()
    private var triangleLine: PolylineMapObject? = null
    private var perimeterLabel: PlacemarkMapObject? = null

    /** Периметр треугольника, в метрах. */
    var perimeter by mutableStateOf<Float?>(null)
        private set

    private val tapListener = object : InputListener {
        override fun onMapTap(map: Map, point: Point) = addPoint(point)
        override fun onMapLongTap(map: Map, point: Point) {}
    }

    init {
        map.addInputListener(tapListener)
        (context as ComponentActivity).lifecycle
            .addObserver(MapLifecycleObserver(mapView))
    }

    fun search(query: String) {
        search.find(query, map) { point ->
            addPoint(point)
            map.move(CameraPosition(point, 15f, 0f, 0f))
        }
    }

    fun clearAll() {
        map.mapObjects.clear()
        points.clear()
        triangleLine = null
        perimeterLabel = null
        perimeter = null
    }

    private fun addPoint(point: Point) {
        map.mapObjects.addPlacemark(point)
        points.add(point)
        redrawTriangle()
    }

    private fun redrawTriangle() {
        triangleLine?.let { map.mapObjects.remove(it) }
        perimeterLabel?.let { map.mapObjects.remove(it) }
        triangleLine = null
        perimeterLabel = null
        perimeter = null

        if (points.size < 3) return

        val a = points[points.size - 3]
        val b = points[points.size - 2]
        val c = points.last()

        val total = distanceMeters(a, b) + distanceMeters(b, c) + distanceMeters(c, a)

        triangleLine = map.mapObjects.addPolyline(Polyline(listOf(a, b, c, a)))
        perimeter = total

        perimeterLabel = map.mapObjects.addPlacemark(
            Point((b.latitude + c.latitude) / 2, (b.longitude + c.longitude) / 2)
        ).apply { setText("${total.toInt()} м") }
    }

    private fun distanceMeters(p: Point, q: Point): Float {
        val dx = q.longitude - p.longitude
        val dy = q.latitude - p.latitude
        // Добавляем .toFloat() в самом конце
        return (sqrt(dx * dx + dy * dy) * 111_320f).toFloat()
    }
}
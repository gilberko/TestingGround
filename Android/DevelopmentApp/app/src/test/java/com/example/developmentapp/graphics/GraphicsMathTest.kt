package com.example.developmentapp.graphics

import com.example.developmentapp.screens.graphics.*
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.hypot
import kotlin.math.sqrt
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GraphicsMathTest {
    private fun same(e: V3, a: V3, eps: Float = 1e-3f) = assertTrue("expected $e, got $a", (e - a).length < eps)
    private val quarter = PI.toFloat() / 2

    @Test fun matrixOrder() {
        val p = V3(1f, 0f, 0f)
        same(V3(10f, 2f, 0f), (M4.translate(10f, 0f) * M4.rotZ(quarter) * M4.scale(2f, 2f)).point(p))
        same(V3(0f, 11f, 0f), (M4.rotZ(quarter) * M4.translate(10f, 0f)).point(p))
        same(V3(0f, 1f, 0f), (M4.translate(10f, 5f) * M4.rotZ(quarter)).dir(p))
    }

    @Test fun rotationsAreRightHanded() {
        same(V3(0f, 0f, 1f), M4.rotX(quarter).point(V3(0f, 1f, 0f)))
        same(V3(1f, 0f, 0f), M4.rotY(quarter).point(V3(0f, 0f, 1f)))
        same(V3(0f, 0f, 1f), V3(1f, 0f, 0f) cross V3(0f, 1f, 0f))
    }

    @Test fun projectionOfTheLessonCube() {
        val m = M4.perspective(rad(60f), 1f, .1f, 100f) * M4.lookAt(V3(0f, 0f, 5f), V3(0f, 0f, 0f))
        fun px(z: Float): Pair<Float, Float> { val n = (m * V4(1f, 1f, z, 1f)).divided(); return (n.x + 1) * 200 to (1 - n.y) * 200 }
        assertEquals(286.6f, px(1f).first, .05f); assertEquals(113.4f, px(1f).second, .05f)
        assertEquals(257.7f, px(-1f).first, .05f); assertEquals(142.3f, px(-1f).second, .05f)
        assertEquals(0f, (m * V4(0f, 0f, 4.9f, 1f)).divided().z, 1e-3f)
        assertEquals(1f, (m * V4(0f, 0f, -95f, 1f)).divided().z, 1e-3f)
    }

    @Test fun quaternions() {
        val q = Quat.axisAngle(V3(0f, 1f, 0f), quarter)
        same(M4.rotY(quarter).point(V3(1f, 2f, 3f)), q.rotate(V3(1f, 2f, 3f)))
        val a = Quat.axisAngle(V3(0f, 0f, 1f), 0f); val b = Quat.axisAngle(V3(0f, 0f, 1f), quarter)
        same(V3(sqrt(.5f), sqrt(.5f), 0f), Quat.slerp(a, b, .5f).rotate(V3(1f, 0f, 0f)))
        val x = Quat.axisAngle(V3(1f, 0f, 0f), quarter); same(b.rotate(x.rotate(V3(0f, 1f, 0f))), (b * x).rotate(V3(0f, 1f, 0f)))
    }

    @Test fun lineAndCircle() {
        assertEquals(listOf(0 to 0, 1 to 0, 2 to 1, 3 to 1), bresenham(0, 0, 3, 1))
        for ((x, y) in listOf(7 to 3, -7 to 3, 3 to -9, -4 to -4, 0 to 5, 0 to 0)) { val l = bresenham(0, 0, x, y); assertEquals(0 to 0, l.first()); assertEquals(x to y, l.last()); assertEquals(maxOf(abs(x), abs(y)) + 1, l.size) }
        assertTrue(midpointCircle(0, 0, 12).all { (x, y) -> abs(hypot(x.toFloat(), y.toFloat()) - 12) < .8f })
    }

    @Test fun barycentricWeights() {
        val a = V3(0f, 0f, 0f); val b = V3(10f, 0f, 0f); val c = V3(0f, 10f, 0f)
        same(V3(.5f, .3f, .2f), barycentric(a, b, c, 3f, 2f)!!)
        val out = barycentric(a, b, c, 9f, 9f); assertTrue(out == null || minOf(out.x, out.y, out.z) < 0)
    }

    @Test fun rayHitsSphere() {
        assertEquals(4f, raySphere(V3(0f, 0f, 5f), V3(0f, 0f, -1f), V3(0f, 0f, 0f), 1f)!!, 1e-3f)
        assertNull(raySphere(V3(0f, 3f, 5f), V3(0f, 0f, -1f), V3(0f, 0f, 0f), 1f))
        assertNotNull(raySphere(V3(0f, 0f, 0f), V3(0f, 0f, -1f), V3(0f, 0f, 0f), 1f))
        same(V3(1f, 1f, 0f), reflect(V3(1f, -1f, 0f), V3(0f, 1f, 0f)))
    }

    @Test fun inverseKinematics() {
        val r = twoBoneIk(0f, 0f, 5f, 4f, 6f, 3f)
        assertEquals(6f, r[2], .01f); assertEquals(3f, r[3], .01f); assertEquals(5f, hypot(r[0], r[1]), .01f); assertEquals(4f, hypot(r[2] - r[0], r[3] - r[1]), .01f)
        val far = twoBoneIk(0f, 0f, 5f, 4f, 100f, 0f); assertEquals(9f, far[2], .05f)
    }

    @Test fun clothStaysTogether() { val c = Cloth(17, 11, 11f, 0f, 0f); repeat(600) { c.step(.1f) }; assertTrue("stretch ${c.maxStretch()}", c.maxStretch() < 1.25f && c.x.all { it.isFinite() }) }

    @Test fun toneCurves() { var last = -1f; for (i in 0..100) { val v = aces(i / 10f); assertTrue(v in 0f..1f && v >= last); last = v }; assertEquals(.5f, reinhard(1f), 1e-4f) }
}

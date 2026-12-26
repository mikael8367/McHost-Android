package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.HandlerThread;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cz extends Thread implements SurfaceTexture.OnFrameAvailableListener {
    public static final float[] X = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    public final float[] C;
    public final float[] D;
    public float E;
    public float F;
    public float G;
    public int H;
    public int I;
    public SurfaceTexture J;
    public SurfaceTexture K;
    public int L;
    public int M;
    public int N;
    public final FloatBuffer O;
    public final CountDownLatch P;
    public final Object Q;
    public EGL10 R;
    public EGLDisplay S;
    public EGLContext T;
    public EGLSurface U;
    public volatile boolean V;
    public volatile boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bz f7054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f7055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f7056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f7057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f7058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f7059f;

    public cz(Context context) {
        super("SphericalVideoProcessor");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.O = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(X).position(0);
        this.f7055b = new float[9];
        this.f7056c = new float[9];
        this.f7057d = new float[9];
        this.f7058e = new float[9];
        this.f7059f = new float[9];
        this.C = new float[9];
        this.D = new float[9];
        this.E = Float.NaN;
        bz bzVar = new bz(context);
        this.f7054a = bzVar;
        bzVar.f6717h = this;
        this.P = new CountDownLatch(1);
        this.Q = new Object();
    }

    public static final void e(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb2 = new StringBuilder(str.length() + 10 + String.valueOf(iGlGetError).length());
            sb2.append(str);
            sb2.append(": glError ");
            sb2.append(iGlGetError);
            Log.e("SphericalVideoRenderer", sb2.toString());
        }
    }

    public static final void f(float[] fArr, float[] fArr2, float[] fArr3) {
        float f10 = fArr2[0] * fArr3[0];
        float f11 = fArr2[1];
        float f12 = fArr3[3];
        float f13 = fArr2[2];
        float f14 = fArr3[6];
        fArr[0] = f10 + (f11 * f12) + (f13 * f14);
        float f15 = fArr2[0];
        float f16 = fArr3[1] * f15;
        float f17 = fArr3[4];
        float f18 = fArr3[7];
        fArr[1] = f16 + (f11 * f17) + (f13 * f18);
        float f19 = f15 * fArr3[2];
        float f20 = fArr2[1];
        float f21 = fArr3[5];
        float f22 = fArr3[8];
        fArr[2] = f19 + (f20 * f21) + (f13 * f22);
        float f23 = fArr2[3];
        float f24 = fArr3[0];
        float f25 = fArr2[4];
        float f26 = fArr2[5];
        fArr[3] = (f23 * f24) + (f12 * f25) + (f26 * f14);
        float f27 = fArr2[3];
        float f28 = fArr3[1];
        fArr[4] = (f27 * f28) + (f25 * f17) + (f26 * f18);
        float f29 = fArr3[2];
        fArr[5] = (f27 * f29) + (fArr2[4] * f21) + (f26 * f22);
        float f30 = fArr2[6] * f24;
        float f31 = fArr2[7];
        float f32 = fArr3[3] * f31;
        float f33 = fArr2[8];
        fArr[6] = f30 + f32 + (f14 * f33);
        float f34 = fArr2[6];
        float f35 = f18 * f33;
        fArr[7] = f35 + (f31 * fArr3[4]) + (f28 * f34);
        fArr[8] = (f34 * f29) + (fArr2[7] * fArr3[5]) + (f33 * f22);
    }

    public static final void g(float[] fArr, float f10) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d10 = f10;
        fArr[4] = (float) Math.cos(d10);
        fArr[5] = (float) (-Math.sin(d10));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d10);
        fArr[8] = (float) Math.cos(d10);
    }

    public static final void h(float[] fArr, float f10) {
        double d10 = f10;
        fArr[0] = (float) Math.cos(d10);
        fArr[1] = (float) (-Math.sin(d10));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d10);
        fArr[4] = (float) Math.cos(d10);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    public static final int i(int i4, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i4);
        e("createShader");
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            e("shaderSource");
            GLES20.glCompileShader(iGlCreateShader);
            e("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            e("getShaderiv");
            if (iArr[0] == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 26);
                sb2.append("Could not compile shader ");
                sb2.append(i4);
                sb2.append(":");
                Log.e("SphericalVideoRenderer", sb2.toString());
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                e("deleteShader");
                return 0;
            }
        }
        return iGlCreateShader;
    }

    public final void a(int i4, int i10) {
        Object obj = this.Q;
        synchronized (obj) {
            this.I = i4;
            this.H = i10;
            this.V = true;
            obj.notifyAll();
        }
    }

    public final void b() {
        Object obj = this.Q;
        synchronized (obj) {
            this.W = true;
            this.K = null;
            obj.notifyAll();
        }
    }

    public final void c(float f10, float f11) {
        int i4 = this.I;
        int i10 = this.H;
        if (i4 <= i10) {
            i4 = i10;
        }
        float f12 = i4;
        this.F -= (f10 * 1.7453293f) / f12;
        float f13 = this.G - ((f11 * 1.7453293f) / f12);
        this.G = f13;
        if (f13 < -1.5707964f) {
            this.G = -1.5707964f;
            f13 = -1.5707964f;
        }
        if (f13 > 1.5707964f) {
            this.G = 1.5707964f;
        }
    }

    public final void d() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.U;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            this.R.eglMakeCurrent(this.S, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.R.eglDestroySurface(this.S, this.U);
            this.U = null;
        }
        EGLContext eGLContext = this.T;
        if (eGLContext != null) {
            this.R.eglDestroyContext(this.S, eGLContext);
            this.T = null;
        }
        EGLDisplay eGLDisplay = this.S;
        if (eGLDisplay != null) {
            this.R.eglTerminate(eGLDisplay);
            this.S = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.N++;
        Object obj = this.Q;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:6:0x0020  */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z2;
        int iGlCreateProgram;
        if (this.K == null) {
            int i4 = z7.z.f37050b;
            a8.m.c("SphericalVideoProcessor started with no output texture.");
            this.P.countDown();
            return;
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.R = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.S = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY && this.R.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGLConfig eGLConfig = (this.R.eglChooseConfig(this.S, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) && iArr[0] > 0) ? eGLConfigArr[0] : null;
            if (eGLConfig == null) {
                z2 = false;
            } else {
                EGL10 egl11 = this.R;
                EGLDisplay eGLDisplay = this.S;
                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                EGLContext eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                this.T = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == eGLContext) {
                    z2 = false;
                } else {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = this.R.eglCreateWindowSurface(this.S, eGLConfig, this.K, null);
                    this.U = eGLSurfaceEglCreateWindowSurface;
                    if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE || !this.R.eglMakeCurrent(this.S, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.T)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
            }
        } else {
            z2 = false;
        }
        ul ulVar = yl.f14945d2;
        v7.r rVar = v7.r.f34166e;
        int i10 = i(35633, !((String) rVar.f34169c.a(ulVar)).equals(ulVar.c()) ? (String) rVar.f34169c.a(ulVar) : "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}");
        if (i10 == 0) {
            iGlCreateProgram = 0;
        } else {
            ul ulVar2 = yl.f14963e2;
            int i11 = i(35632, !((String) rVar.f34169c.a(ulVar2)).equals(ulVar2.c()) ? (String) rVar.f34169c.a(ulVar2) : "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}");
            if (i11 == 0) {
                iGlCreateProgram = 0;
            } else {
                iGlCreateProgram = GLES20.glCreateProgram();
                e("createProgram");
                if (iGlCreateProgram != 0) {
                    GLES20.glAttachShader(iGlCreateProgram, i10);
                    e("attachShader");
                    GLES20.glAttachShader(iGlCreateProgram, i11);
                    e("attachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    e("linkProgram");
                    int[] iArr2 = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
                    e("getProgramiv");
                    if (iArr2[0] != 1) {
                        Log.e("SphericalVideoRenderer", "Could not link program: ");
                        Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        GLES20.glDeleteProgram(iGlCreateProgram);
                        e("deleteProgram");
                        iGlCreateProgram = 0;
                    } else {
                        GLES20.glValidateProgram(iGlCreateProgram);
                        e("validateProgram");
                    }
                }
            }
        }
        this.L = iGlCreateProgram;
        GLES20.glUseProgram(iGlCreateProgram);
        e("useProgram");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.L, "aPosition");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.O);
        e("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        e("enableVertexAttribArray");
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr3, 0);
        e("genTextures");
        int i12 = iArr3[0];
        GLES20.glBindTexture(36197, i12);
        e("bindTextures");
        GLES20.glTexParameteri(36197, 10240, 9729);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10243, 33071);
        e("texParameteri");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.L, "uVMat");
        this.M = iGlGetUniformLocation;
        GLES20.glUniformMatrix3fv(iGlGetUniformLocation, 1, false, new float[]{1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, 0);
        int i13 = this.L;
        if (!z2 || i13 == 0) {
            String strValueOf = String.valueOf(GLUtils.getEGLErrorString(this.R.eglGetError()));
            int i14 = z7.z.f37050b;
            String strConcat = "EGL initialization failed: ".concat(strValueOf);
            a8.m.c(strConcat);
            u7.k.C.f33314h.d("SphericalVideoProcessor.run.1", new Throwable(strConcat));
            d();
            this.P.countDown();
            return;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(i12);
        this.J = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.P.countDown();
        bz bzVar = this.f7054a;
        if (bzVar.f6716g == null) {
            SensorManager sensorManager = bzVar.f6710a;
            Sensor defaultSensor = sensorManager.getDefaultSensor(11);
            if (defaultSensor == null) {
                int i15 = z7.z.f37050b;
                a8.m.c("No Sensor of TYPE_ROTATION_VECTOR");
            } else {
                HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
                handlerThread.start();
                tx0 tx0Var = new tx0(handlerThread.getLooper(), 0);
                bzVar.f6716g = tx0Var;
                if (!sensorManager.registerListener(bzVar, defaultSensor, 0, tx0Var)) {
                    int i16 = z7.z.f37050b;
                    a8.m.c("SensorManager.registerListener failed.");
                    bzVar.b();
                }
            }
        }
        try {
            try {
                try {
                    this.V = true;
                    while (!this.W) {
                        while (this.N > 0) {
                            this.J.updateTexImage();
                            this.N--;
                        }
                        float[] fArr = this.f7055b;
                        if (bzVar.c(fArr)) {
                            if (Float.isNaN(this.E)) {
                                float[] fArr2 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
                                float f10 = fArr[0];
                                float f11 = fArr2[0];
                                float f12 = fArr[1];
                                float f13 = fArr2[1];
                                float[] fArr3 = {(fArr[2] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (f12 * f13) + (f10 * f11), (fArr[5] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (fArr[4] * f13) + (fArr[3] * f11), (fArr[8] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (fArr[7] * f13) + (fArr[6] * f11)};
                                this.E = -(((float) Math.atan2(fArr3[1], fArr3[0])) - 1.5707964f);
                            }
                            h(this.C, this.E + this.F);
                        } else {
                            g(fArr, -1.5707964f);
                            h(this.C, this.F);
                        }
                        float[] fArr4 = this.f7056c;
                        g(fArr4, 1.5707964f);
                        float[] fArr5 = this.f7057d;
                        f(fArr5, this.C, fArr4);
                        float[] fArr6 = this.f7058e;
                        f(fArr6, fArr, fArr5);
                        float[] fArr7 = this.f7059f;
                        g(fArr7, this.G);
                        float[] fArr8 = this.D;
                        f(fArr8, fArr7, fArr6);
                        GLES20.glUniformMatrix3fv(this.M, 1, false, fArr8, 0);
                        GLES20.glDrawArrays(5, 0, 4);
                        e("drawArrays");
                        GLES20.glFinish();
                        this.R.eglSwapBuffers(this.S, this.U);
                        if (this.V) {
                            GLES20.glViewport(0, 0, this.I, this.H);
                            e("viewport");
                            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.L, "uFOVx");
                            int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.L, "uFOVy");
                            int i17 = this.I;
                            int i18 = this.H;
                            if (i17 > i18) {
                                GLES20.glUniform1f(iGlGetUniformLocation2, 0.87266463f);
                                GLES20.glUniform1f(iGlGetUniformLocation3, (this.H * 0.87266463f) / this.I);
                            } else {
                                GLES20.glUniform1f(iGlGetUniformLocation2, (i17 * 0.87266463f) / i18);
                                GLES20.glUniform1f(iGlGetUniformLocation3, 0.87266463f);
                            }
                            this.V = false;
                        }
                        try {
                            Object obj = this.Q;
                            synchronized (obj) {
                                try {
                                    if (!this.W && !this.V && this.N == 0) {
                                        obj.wait();
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (IllegalStateException unused2) {
                    int i19 = z7.z.f37050b;
                    a8.m.f("SphericalVideoProcessor halted unexpectedly.");
                }
            } catch (Throwable th3) {
                int i20 = z7.z.f37050b;
                a8.m.d("SphericalVideoProcessor died.", th3);
                u7.k.C.f33314h.d("SphericalVideoProcessor.run.2", th3);
            }
            this.f7054a.b();
            this.J.setOnFrameAvailableListener(null);
            this.J = null;
            d();
        } catch (Throwable th4) {
            this.f7054a.b();
            this.J.setOnFrameAvailableListener(null);
            this.J = null;
            d();
            throw th4;
        }
    }
}

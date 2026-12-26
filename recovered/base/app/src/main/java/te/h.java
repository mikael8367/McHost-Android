package te;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import cf.r3;
import cf.th;
import com.google.android.gms.common.api.internal.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import se.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f32939m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Camera f32940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Camera.CameraInfo f32941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f32942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public md.b f32943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f32945f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j0 f32947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f32948i;
    public u j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f32946g = new i();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32949k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f32950l = new g(this);

    public h(Context context) {
    }

    public final int a() {
        int i4 = this.f32947h.f6013b;
        int i10 = 0;
        if (i4 != 0) {
            if (i4 == 1) {
                i10 = 90;
            } else if (i4 == 2) {
                i10 = 180;
            } else if (i4 == 3) {
                i10 = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.f32941b;
        int i11 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i10) % 360)) % 360 : ((cameraInfo.orientation - i10) + 360) % 360;
        Log.i("h", "Camera Display Orientation: " + i11);
        return i11;
    }

    public final void b() {
        if (this.f32940a == null) {
            throw new RuntimeException("Camera not open");
        }
        try {
            int iA = a();
            this.f32949k = iA;
            this.f32940a.setDisplayOrientation(iA);
        } catch (Exception unused) {
            Log.w("h", "Failed to set rotation.");
        }
        try {
            d(false);
        } catch (Exception unused2) {
            try {
                d(true);
            } catch (Exception unused3) {
                Log.w("h", "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f32940a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.j = this.f32948i;
        } else {
            this.j = new u(previewSize.width, previewSize.height);
        }
        this.f32950l.f32937b = this.j;
    }

    public final void c() {
        int iW = th.w(this.f32946g.f32951a);
        Camera cameraOpen = iW == -1 ? null : Camera.open(iW);
        this.f32940a = cameraOpen;
        if (cameraOpen == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iW2 = th.w(this.f32946g.f32951a);
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f32941b = cameraInfo;
        Camera.getCameraInfo(iW2, cameraInfo);
    }

    public final void d(boolean z2) {
        String string;
        Camera.Parameters parameters = this.f32940a.getParameters();
        String str = this.f32945f;
        if (str == null) {
            this.f32945f = parameters.flatten();
        } else {
            parameters.unflatten(str);
        }
        if (parameters == null) {
            Log.w("h", "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        Log.i("h", "Initial camera parameters: " + parameters.flatten());
        if (z2) {
            Log.w("h", "In camera config safe mode -- most settings will not be honored");
        }
        this.f32946g.getClass();
        int i4 = c.f32918a;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String strA = c.a("focus mode", supportedFocusModes, "auto");
        if (!z2 && strA == null) {
            strA = c.a("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strA != null) {
            if (strA.equals(parameters.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to ".concat(strA));
            } else {
                parameters.setFocusMode(strA);
            }
        }
        if (!z2) {
            c.b(parameters, false);
            this.f32946g.getClass();
            this.f32946g.getClass();
            this.f32946g.getClass();
        }
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                arrayList.add(new u(previewSize.width, previewSize.height));
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new u(size.width, size.height));
            }
        }
        int[] iArr = null;
        if (arrayList.size() == 0) {
            this.f32948i = null;
        } else {
            j0 j0Var = this.f32947h;
            int i10 = this.f32949k;
            if (i10 == -1) {
                throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
            }
            boolean z8 = i10 % 180 != 0;
            u uVar = (u) j0Var.f6014c;
            if (uVar == null) {
                uVar = null;
            } else if (z8) {
                uVar = new u(uVar.f32162b, uVar.f32161a);
            }
            k kVar = (k) j0Var.f6015d;
            kVar.getClass();
            if (uVar != null) {
                Collections.sort(arrayList, new r3(kVar, uVar));
            }
            Log.i("k", "Viewfinder size: " + uVar);
            Log.i("k", "Preview in order of preference: " + arrayList);
            u uVar2 = (u) arrayList.get(0);
            this.f32948i = uVar2;
            parameters.setPreviewSize(uVar2.f32161a, uVar2.f32162b);
        }
        if (Build.DEVICE.equals("glass-1")) {
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            StringBuilder sb2 = new StringBuilder("Supported FPS ranges: ");
            if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
                string = "[]";
            } else {
                StringBuilder sb3 = new StringBuilder("[");
                Iterator<int[]> it = supportedPreviewFpsRange.iterator();
                while (it.hasNext()) {
                    sb3.append(Arrays.toString(it.next()));
                    if (it.hasNext()) {
                        sb3.append(", ");
                    }
                }
                sb3.append(']');
                string = sb3.toString();
            }
            sb2.append(string);
            Log.i("CameraConfiguration", sb2.toString());
            if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                for (int[] iArr2 : supportedPreviewFpsRange) {
                    int i11 = iArr2[0];
                    int i12 = iArr2[1];
                    if (i11 >= 10000 && i12 <= 20000) {
                        iArr = iArr2;
                        break;
                    }
                }
                if (iArr == null) {
                    Log.i("CameraConfiguration", "No suitable FPS range?");
                } else {
                    int[] iArr3 = new int[2];
                    parameters.getPreviewFpsRange(iArr3);
                    if (Arrays.equals(iArr3, iArr)) {
                        Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(iArr));
                    } else {
                        Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(iArr));
                        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
                    }
                }
            }
        }
        Log.i("h", "Final camera parameters: " + parameters.flatten());
        this.f32940a.setParameters(parameters);
    }

    public final void e(boolean z2) {
        String flashMode;
        Camera camera = this.f32940a;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (z2 != ((parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true)) {
                    b bVar = this.f32942c;
                    if (bVar != null) {
                        bVar.c();
                    }
                    Camera.Parameters parameters2 = this.f32940a.getParameters();
                    c.b(parameters2, z2);
                    this.f32946g.getClass();
                    this.f32940a.setParameters(parameters2);
                    b bVar2 = this.f32942c;
                    if (bVar2 != null) {
                        bVar2.f32912a = false;
                        bVar2.b();
                    }
                }
            } catch (RuntimeException e10) {
                Log.e("h", "Failed to set torch", e10);
            }
        }
    }

    public final void f() {
        Camera camera = this.f32940a;
        if (camera == null || this.f32944e) {
            return;
        }
        camera.startPreview();
        this.f32944e = true;
        this.f32942c = new b(this.f32940a, this.f32946g);
        i iVar = this.f32946g;
        md.b bVar = new md.b();
        bVar.f28173a = this;
        bVar.f28174b = new Handler();
        this.f32943d = bVar;
        iVar.getClass();
    }
}

package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.lg;
import com.google.android.gms.internal.ads.zn0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import id.a;
import id.d;
import id.h;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import md.e;
import md.f;
import se.g;
import se.j;
import te.i;
import u2.b;
import u8.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class CaptureActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f18699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DecoratedBarcodeView f18700b;

    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z2;
        Set setNoneOf;
        int intExtra;
        int i4;
        super.onCreate(bundle);
        setContentView(R.layout.zxing_capture);
        this.f18700b = (DecoratedBarcodeView) findViewById(R.id.zxing_barcode_scanner);
        DecoratedBarcodeView decoratedBarcodeView = this.f18700b;
        j jVar = new j(this, decoratedBarcodeView);
        this.f18699a = jVar;
        Intent intent = getIntent();
        getWindow().addFlags(128);
        if (bundle != null) {
            jVar.f32132c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                if (jVar.f32132c == -1) {
                    int rotation = getWindowManager().getDefaultDisplay().getRotation();
                    int i10 = getResources().getConfiguration().orientation;
                    if (i10 == 2) {
                        if (rotation == 0 || rotation == 1) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                    } else if (i10 == 1) {
                        i4 = (rotation == 0 || rotation == 3) ? 1 : 9;
                    } else {
                        i4 = 0;
                    }
                    jVar.f32132c = i4;
                }
                setRequestedOrientation(jVar.f32132c);
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                Pattern pattern = e.f28175a;
                String stringExtra = intent.getStringExtra("SCAN_FORMATS");
                EnumMap enumMap = null;
                List listAsList = stringExtra != null ? Arrays.asList(e.f28175a.split(stringExtra)) : null;
                String stringExtra2 = intent.getStringExtra("SCAN_MODE");
                if (listAsList != null) {
                    setNoneOf = EnumSet.noneOf(a.class);
                    try {
                        Iterator it = listAsList.iterator();
                        while (it.hasNext()) {
                            setNoneOf.add(a.valueOf((String) it.next()));
                        }
                    } catch (IllegalArgumentException unused) {
                        if (stringExtra2 != null) {
                            setNoneOf = (Set) e.f28176b.get(stringExtra2);
                        } else {
                            setNoneOf = null;
                        }
                    }
                } else if (stringExtra2 != null) {
                    setNoneOf = (Set) e.f28176b.get(stringExtra2);
                } else {
                    setNoneOf = null;
                }
                int i11 = f.f28177a;
                Bundle extras = intent.getExtras();
                if (extras != null && !extras.isEmpty()) {
                    enumMap = new EnumMap(d.class);
                    for (d dVar : d.values()) {
                        if (dVar != d.f23846e && dVar != d.F && dVar != d.f23844c) {
                            String strName = dVar.name();
                            Class cls = dVar.f23848a;
                            if (extras.containsKey(strName)) {
                                if (cls.equals(Void.class)) {
                                    enumMap.put(dVar, Boolean.TRUE);
                                } else {
                                    Object obj = extras.get(strName);
                                    if (cls.isInstance(obj)) {
                                        enumMap.put(dVar, obj);
                                    } else {
                                        Log.w("f", "Ignoring hint " + dVar + " because it is not assignable from " + obj);
                                    }
                                }
                            }
                        }
                    }
                    Log.i("f", "Hints from the Intent: " + enumMap);
                }
                i iVar = new i();
                if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
                    iVar.f32951a = intExtra;
                }
                if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
                    decoratedBarcodeView.f18701a.setTorch(true);
                }
                String stringExtra3 = intent.getStringExtra("PROMPT_MESSAGE");
                if (stringExtra3 != null) {
                    decoratedBarcodeView.setStatusText(stringExtra3);
                }
                int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
                String stringExtra4 = intent.getStringExtra("CHARACTER_SET");
                new h().c(enumMap);
                decoratedBarcodeView.f18701a.setCameraSettings(iVar);
                BarcodeView barcodeView = decoratedBarcodeView.f18701a;
                m mVar = new m(6, false);
                mVar.f33375c = setNoneOf;
                mVar.f33376d = enumMap;
                mVar.f33377e = stringExtra4;
                mVar.f33374b = intExtra2;
                barcodeView.setDecoderFactory(mVar);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                jVar.f32138i.f20777b = false;
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                boolean booleanExtra = intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true);
                String stringExtra5 = intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE");
                jVar.f32134e = booleanExtra;
                if (stringExtra5 == null) {
                    stringExtra5 = "";
                }
                jVar.f32135f = stringExtra5;
            }
            if (intent.hasExtra("TIMEOUT")) {
                z2 = true;
                jVar.j.postDelayed(new g(jVar, 1), intent.getLongExtra("TIMEOUT", 0L));
            } else {
                z2 = true;
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                jVar.f32133d = z2;
            }
        }
        j jVar2 = this.f18699a;
        DecoratedBarcodeView decoratedBarcodeView2 = jVar2.f32131b;
        n6.d dVar2 = jVar2.f32140l;
        BarcodeView barcodeView2 = decoratedBarcodeView2.f18701a;
        j7 j7Var = new j7(27, decoratedBarcodeView2, dVar2);
        barcodeView2.W = 2;
        barcodeView2.f18695a0 = j7Var;
        barcodeView2.h();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        j jVar = this.f18699a;
        jVar.f32136g = true;
        jVar.f32137h.b();
        jVar.j.removeCallbacksAndMessages(null);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        return this.f18700b.onKeyDown(i4, keyEvent) || super.onKeyDown(i4, keyEvent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        j jVar = this.f18699a;
        jVar.f32137h.b();
        BarcodeView barcodeView = jVar.f32131b.f18701a;
        te.f cameraInstance = barcodeView.getCameraInstance();
        barcodeView.g();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.f32931g && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        j jVar = this.f18699a;
        jVar.getClass();
        if (i4 == 250) {
            if (iArr.length > 0 && iArr[0] == 0) {
                jVar.f32131b.f18701a.c();
                return;
            }
            Intent intent = new Intent("com.google.zxing.client.android.SCAN");
            intent.putExtra("MISSING_CAMERA_PERMISSION", true);
            jVar.f32130a.setResult(0, intent);
            if (jVar.f32134e) {
                jVar.b(jVar.f32135f);
            } else {
                jVar.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        j jVar = this.f18699a;
        CaptureActivity captureActivity = jVar.f32130a;
        if (b.a(captureActivity, "android.permission.CAMERA") == 0) {
            jVar.f32131b.f18701a.c();
        } else if (!jVar.f32141m) {
            t2.b.d(captureActivity, new String[]{"android.permission.CAMERA"}, 250);
            jVar.f32141m = true;
        }
        zn0 zn0Var = jVar.f32137h;
        if (!zn0Var.f15719a) {
            ((CaptureActivity) zn0Var.f15721c).registerReceiver((lg) zn0Var.f15722d, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            zn0Var.f15719a = true;
        }
        Handler handler = (Handler) zn0Var.f15723e;
        handler.removeCallbacksAndMessages(null);
        if (zn0Var.f15720b) {
            handler.postDelayed((g) zn0Var.f15724f, 300000L);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.f18699a.f32132c);
    }
}

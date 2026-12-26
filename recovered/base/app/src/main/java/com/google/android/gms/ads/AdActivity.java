package com.google.android.gms.ads;

import a8.m;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.qu;
import e9.b;
import v7.c;
import v7.n;
import v7.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AdActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qu f5891a;

    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i10, Intent intent) {
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.J3(i4, i10, intent);
            }
        } catch (Exception e10) {
            m.i("#007 Could not call remote method.", e10);
        }
        super.onActivityResult(i4, i10, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            qu quVar = this.f5891a;
            if (quVar != null && !quVar.zzf()) {
                return;
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
        super.onBackPressed();
        try {
            qu quVar2 = this.f5891a;
            if (quVar2 != null) {
                quVar2.zzd();
            }
        } catch (RemoteException e11) {
            m.i("#007 Could not call remote method.", e11);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.O(new b(configuration));
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m.a("AdActivity onCreate");
        n nVar = p.f34156g.f34158b;
        nVar.getClass();
        c cVar = new c(nVar, this);
        Intent intent = getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            m.c("useClientJar flag not found in activity intent extras.");
        }
        qu quVar = (qu) cVar.d(this, booleanExtra);
        this.f5891a = quVar;
        if (quVar == null) {
            m.i("#007 Could not call remote method.", null);
            finish();
            return;
        }
        try {
            quVar.g0(bundle);
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        m.a("AdActivity onDestroy");
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.J();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        m.a("AdActivity onPause");
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.zzk();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.e1(i4, strArr, iArr);
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        m.a("AdActivity onRestart");
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.zzh();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        m.a("AdActivity onResume");
        super.onResume();
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.zzj();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.p1(bundle);
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        m.a("AdActivity onStart");
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.zzi();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        m.a("AdActivity onStop");
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.k();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            qu quVar = this.f5891a;
            if (quVar != null) {
                quVar.zze();
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i4) {
        super.setContentView(i4);
        qu quVar = this.f5891a;
        if (quVar != null) {
            try {
                quVar.u();
            } catch (RemoteException e10) {
                m.i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        qu quVar = this.f5891a;
        if (quVar != null) {
            try {
                quVar.u();
            } catch (RemoteException e10) {
                m.i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        qu quVar = this.f5891a;
        if (quVar != null) {
            try {
                quVar.u();
            } catch (RemoteException e10) {
                m.i("#007 Could not call remote method.", e10);
            }
        }
    }
}

package g4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.p0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends d.o implements t2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22041d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5.j f22038a = new q5.j(new o(this), 15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.x f22039b = new androidx.lifecycle.x(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22042e = true;

    public p() {
        getSavedStateRegistry().c("android:support:lifecycle", new p0(this, 2));
        final int i4 = 0;
        addOnConfigurationChangedListener(new d3.a(this) { // from class: g4.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p f22035b;

            {
                this.f22035b = this;
            }

            @Override // d3.a
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        this.f22035b.f22038a.n();
                        break;
                    default:
                        this.f22035b.f22038a.n();
                        break;
                }
            }
        });
        final int i10 = 1;
        addOnNewIntentListener(new d3.a(this) { // from class: g4.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p f22035b;

            {
                this.f22035b = this;
            }

            @Override // d3.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        this.f22035b.f22038a.n();
                        break;
                    default:
                        this.f22035b.f22038a.n();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new d.f(this, i10));
    }

    public static boolean i(c0 c0Var) {
        boolean zI = false;
        for (m mVar : c0Var.f21927c.h()) {
            if (mVar != null) {
                o oVar = mVar.O;
                if ((oVar == null ? null : oVar.E) != null) {
                    zI |= i(mVar.g());
                }
                if (mVar.h0.f1519d.compareTo(androidx.lifecycle.o.f1481d) >= 0) {
                    mVar.h0.h(androidx.lifecycle.o.f1480c);
                    zI = true;
                }
            }
        }
        return zI;
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f22040c);
            printWriter.print(" mResumed=");
            printWriter.print(this.f22041d);
            printWriter.print(" mStopped=");
            printWriter.print(this.f22042e);
            if (getApplication() != null) {
                new j7(this, getViewModelStore()).y(str2, printWriter);
            }
            ((o) this.f22038a.f30337b).D.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final c0 h() {
        return ((o) this.f22038a.f30337b).D;
    }

    @Override // d.o, android.app.Activity
    public void onActivityResult(int i4, int i10, Intent intent) {
        this.f22038a.n();
        super.onActivityResult(i4, i10, intent);
    }

    @Override // d.o, t2.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f22039b.f(androidx.lifecycle.n.ON_CREATE);
        c0 c0Var = ((o) this.f22038a.f30337b).D;
        c0Var.E = false;
        c0Var.F = false;
        c0Var.L.f21968f = false;
        c0Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((o) this.f22038a.f30337b).D.f21930f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((o) this.f22038a.f30337b).D.k();
        this.f22039b.f(androidx.lifecycle.n.ON_DESTROY);
    }

    @Override // d.o, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        if (i4 == 6) {
            return ((o) this.f22038a.f30337b).D.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f22041d = false;
        ((o) this.f22038a.f30337b).D.t(5);
        this.f22039b.f(androidx.lifecycle.n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f22039b.f(androidx.lifecycle.n.ON_RESUME);
        c0 c0Var = ((o) this.f22038a.f30337b).D;
        c0Var.E = false;
        c0Var.F = false;
        c0Var.L.f21968f = false;
        c0Var.t(7);
    }

    @Override // d.o, android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        this.f22038a.n();
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        q5.j jVar = this.f22038a;
        jVar.n();
        super.onResume();
        this.f22041d = true;
        ((o) jVar.f30337b).D.y(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        q5.j jVar = this.f22038a;
        jVar.n();
        o oVar = (o) jVar.f30337b;
        super.onStart();
        this.f22042e = false;
        if (!this.f22040c) {
            this.f22040c = true;
            c0 c0Var = oVar.D;
            c0Var.E = false;
            c0Var.F = false;
            c0Var.L.f21968f = false;
            c0Var.t(4);
        }
        oVar.D.y(true);
        this.f22039b.f(androidx.lifecycle.n.ON_START);
        c0 c0Var2 = oVar.D;
        c0Var2.E = false;
        c0Var2.F = false;
        c0Var2.L.f21968f = false;
        c0Var2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f22038a.n();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f22042e = true;
        while (i(h())) {
        }
        c0 c0Var = ((o) this.f22038a.f30337b).D;
        c0Var.F = true;
        c0Var.L.f21968f = true;
        c0Var.t(4);
        this.f22039b.f(androidx.lifecycle.n.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((o) this.f22038a.f30337b).D.f21930f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}

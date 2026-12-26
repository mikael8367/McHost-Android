package g2;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import cf.ii;
import cf.nh;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r8.i f21859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f21861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f21864f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21865g = true;

    public q(u uVar, r8.i iVar) {
        this.f21859a = iVar;
        this.f21861c = uVar;
    }

    public final void a(j jVar) {
        this.f21860b++;
        try {
            this.f21864f.add(jVar);
        } finally {
            b();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [kg.c, kotlin.jvm.internal.n] */
    public final boolean b() {
        int i4 = this.f21860b - 1;
        this.f21860b = i4;
        if (i4 == 0) {
            ArrayList arrayList = this.f21864f;
            if (!arrayList.isEmpty()) {
                ((x) this.f21859a.f31512a).f21886e.invoke(wf.m.P0(arrayList));
                arrayList.clear();
            }
        }
        return this.f21860b > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z2 = this.f21865g;
        if (!z2) {
            return z2;
        }
        this.f21860b++;
        return true;
    }

    public final void c(int i4) {
        sendKeyEvent(new KeyEvent(0, i4));
        sendKeyEvent(new KeyEvent(1, i4));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i4) {
        boolean z2 = this.f21865g;
        if (z2) {
            return false;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f21864f.clear();
        this.f21860b = 0;
        this.f21865g = false;
        ArrayList arrayList = ((x) this.f21859a.f31512a).f21890i;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (kotlin.jvm.internal.m.a(((WeakReference) arrayList.get(i4)).get(), this)) {
                arrayList.remove(i4);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z2 = this.f21865g;
        if (z2) {
            return false;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i4, Bundle bundle) {
        boolean z2 = this.f21865g;
        if (z2) {
            return false;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z2 = this.f21865g;
        if (z2) {
            return true;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i4) {
        boolean z2 = this.f21865g;
        if (z2) {
            a(new a(String.valueOf(charSequence), i4));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i10) {
        boolean z2 = this.f21865g;
        if (!z2) {
            return z2;
        }
        a(new h(i4, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i4, int i10) {
        boolean z2 = this.f21865g;
        if (!z2) {
            return z2;
        }
        a(new i(i4, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z2 = this.f21865g;
        if (!z2) {
            return z2;
        }
        a(new k());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i4) {
        u uVar = this.f21861c;
        return TextUtils.getCapsMode(uVar.f21872a.f79a, a2.a0.e(uVar.f21873b), i4);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i4) {
        boolean z2 = (i4 & 1) != 0;
        this.f21863e = z2;
        if (z2) {
            this.f21862d = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return nh.n(this.f21861c);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i4) {
        if (a2.a0.b(this.f21861c.f21873b)) {
            return null;
        }
        return ii.n(this.f21861c).f79a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i4, int i10) {
        return ii.o(this.f21861c, i4).f79a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i4, int i10) {
        return ii.p(this.f21861c, i4).f79a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i4) {
        boolean z2 = this.f21865g;
        if (z2) {
            z2 = false;
            switch (i4) {
                case R.id.selectAll:
                    a(new t(0, this.f21861c.f21872a.f79a.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i4) {
        int i10;
        boolean z2 = this.f21865g;
        if (z2) {
            z2 = true;
            if (i4 != 0) {
                switch (i4) {
                    case 2:
                        i10 = 2;
                        break;
                    case 3:
                        i10 = 3;
                        break;
                    case 4:
                        i10 = 4;
                        break;
                    case 5:
                        i10 = 6;
                        break;
                    case 6:
                        i10 = 7;
                        break;
                    case 7:
                        i10 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i4);
                        i10 = 1;
                        break;
                }
            } else {
                i10 = 1;
            }
            ((x) this.f21859a.f31512a).f21887f.invoke(new l(i10));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z2 = this.f21865g;
        if (z2) {
            return true;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z2) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i4) {
        boolean z2;
        boolean z8;
        boolean z10;
        f fVar;
        boolean z11 = this.f21865g;
        if (!z11) {
            return z11;
        }
        boolean z12 = false;
        boolean z13 = (i4 & 1) != 0;
        boolean z14 = (i4 & 2) != 0;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            z8 = (i4 & 16) != 0;
            z10 = (i4 & 8) != 0;
            boolean z15 = (i4 & 4) != 0;
            if (i10 >= 34 && (i4 & 32) != 0) {
                z12 = true;
            }
            if (z8 || z10 || z15 || z12) {
                z2 = z12;
                z12 = z15;
            } else {
                if (i10 >= 34) {
                    z2 = true;
                    z12 = true;
                } else {
                    z2 = z12;
                    z12 = true;
                }
                z8 = z12;
            }
            fVar = ((x) this.f21859a.f31512a).f21892l;
            synchronized (fVar.f21835c) {
                try {
                    fVar.f21838f = z8;
                    fVar.f21839g = z10;
                    fVar.f21840h = z12;
                    fVar.f21841i = z2;
                    if (z13) {
                        fVar.f21837e = true;
                        if (fVar.j != null) {
                            fVar.a();
                        }
                    }
                    fVar.f21836d = z14;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        z2 = false;
        z8 = true;
        z10 = z8;
        fVar = ((x) this.f21859a.f31512a).f21892l;
        synchronized (fVar.f21835c) {
            fVar.f21838f = z8;
            fVar.f21839g = z10;
            fVar.f21840h = z12;
            fVar.f21841i = z2;
            if (z13) {
                fVar.f21837e = true;
                if (fVar.j != null) {
                    fVar.a();
                }
            }
            fVar.f21836d = z14;
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, vf.d] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f21865g;
        if (!z2) {
            return z2;
        }
        ((BaseInputConnection) ((x) this.f21859a.f31512a).j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i4, int i10) {
        boolean z2 = this.f21865g;
        if (z2) {
            a(new r(i4, i10));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i4) {
        boolean z2 = this.f21865g;
        if (z2) {
            a(new s(String.valueOf(charSequence), i4));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i4, int i10) {
        boolean z2 = this.f21865g;
        if (!z2) {
            return z2;
        }
        a(new t(i4, i10));
        return true;
    }
}

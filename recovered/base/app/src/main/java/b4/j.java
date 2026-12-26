package b4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import com.google.android.gms.internal.ads.zu;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final Object j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile j f1959k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q.f f1961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f1964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f1965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final oc.b f1966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f1968i;

    public j(v vVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1960a = reentrantReadWriteLock;
        this.f1962c = 3;
        i iVar = vVar.f2000a;
        this.f1965f = iVar;
        int i4 = vVar.f2001b;
        this.f1967h = i4;
        this.f1968i = vVar.f2002c;
        this.f1963d = new Handler(Looper.getMainLooper());
        this.f1961b = new q.f(0);
        this.f1966g = new oc.b(5);
        f fVar = new f(this);
        this.f1964e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i4 == 0) {
            try {
                this.f1962c = 0;
            } catch (Throwable th2) {
                this.f1960a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                iVar.a(new e(fVar));
            } catch (Throwable th3) {
                e(th3);
            }
        }
    }

    public static j a() {
        j jVar;
        synchronized (j) {
            try {
                jVar = f1959k;
                if (!(jVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    public static boolean c() {
        return f1959k != null;
    }

    public final int b() {
        this.f1960a.readLock().lock();
        try {
            return this.f1962c;
        } finally {
            this.f1960a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f1967h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f1960a.writeLock().lock();
        try {
            if (this.f1962c == 0) {
                this.f1960a.writeLock().unlock();
                return;
            }
            this.f1962c = 0;
            this.f1960a.writeLock().unlock();
            f fVar = this.f1964e;
            j jVar = (j) fVar.f1958c;
            try {
                jVar.f1965f.a(new e(fVar));
            } catch (Throwable th2) {
                jVar.e(th2);
            }
        } catch (Throwable th3) {
            this.f1960a.writeLock().unlock();
            throw th3;
        }
    }

    public final void e(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f1960a.writeLock().lock();
        try {
            this.f1962c = 2;
            arrayList.addAll(this.f1961b);
            this.f1961b.clear();
            this.f1960a.writeLock().unlock();
            this.f1963d.post(new b3.a(arrayList, this.f1962c, th2));
        } catch (Throwable th3) {
            this.f1960a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0099 A[Catch: all -> 0x007c, TryCatch #3 {all -> 0x007c, blocks: (B:35:0x0054, B:38:0x0059, B:40:0x005d, B:42:0x006a, B:49:0x0089, B:51:0x0093, B:53:0x0096, B:55:0x0099, B:57:0x00a9, B:58:0x00ac), top: B:108:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[Catch: all -> 0x007c, TryCatch #3 {all -> 0x007c, blocks: (B:35:0x0054, B:38:0x0059, B:40:0x005d, B:42:0x006a, B:49:0x0089, B:51:0x0093, B:53:0x0096, B:55:0x0099, B:57:0x00a9, B:58:0x00ac), top: B:108:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    public final CharSequence f(CharSequence charSequence, int i4, int i10) throws Throwable {
        CharSequence charSequence2;
        Throwable th2;
        int i11;
        int i12;
        a0[] a0VarArr;
        int spanStart;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        if (!(i4 <= i10)) {
            throw new IllegalArgumentException("start should be <= than end");
        }
        c0 c0Var = null;
        if (charSequence == null) {
            return null;
        }
        if (!(i4 <= charSequence.length())) {
            throw new IllegalArgumentException("start should be < than charSequence length");
        }
        if (!(i10 <= charSequence.length())) {
            throw new IllegalArgumentException("end should be < than charSequence length");
        }
        if (charSequence.length() == 0 || i4 == i10) {
            return charSequence;
        }
        k9.e eVar = (k9.e) this.f1964e.f1956a;
        eVar.getClass();
        boolean z2 = charSequence instanceof y;
        if (z2) {
            ((y) charSequence).a();
        }
        if (z2) {
            c0Var = new c0((Spannable) charSequence);
            if (c0Var != null) {
                for (a0 a0Var : a0VarArr) {
                    spanStart = c0Var.f1952b.getSpanStart(a0Var);
                    int spanEnd = c0Var.f1952b.getSpanEnd(a0Var);
                    if (spanStart != i10) {
                        c0Var.removeSpan(a0Var);
                    }
                    i4 = Math.min(spanStart, i4);
                    i10 = Math.max(spanEnd, i10);
                }
            }
            i11 = i4;
            i12 = i10;
            if (i11 != i12) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((y) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c0Var = new c0((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z2) {
                        throw th2;
                    }
                    ((y) charSequence2).b();
                    throw th2;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i4 - 1, i10 + 1, a0.class) <= i10) {
                c0Var = new c0();
                c0Var.f1951a = false;
                c0Var.f1952b = new SpannableString(charSequence);
            }
            if (c0Var != null && (a0VarArr = (a0[]) c0Var.f1952b.getSpans(i4, i10, a0.class)) != null && a0VarArr.length > 0) {
                while (i < r5) {
                    spanStart = c0Var.f1952b.getSpanStart(a0Var);
                    int spanEnd2 = c0Var.f1952b.getSpanEnd(a0Var);
                    if (spanStart != i10) {
                        c0Var.removeSpan(a0Var);
                    }
                    i4 = Math.min(spanStart, i4);
                    i10 = Math.max(spanEnd2, i10);
                }
            }
            i11 = i4;
            i12 = i10;
            if (i11 != i12 || i11 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        c0 c0Var2 = (c0) eVar.p(charSequence2, i11, i12, Integer.MAX_VALUE, false, new zu(c0Var, (oc.b) eVar.f25506b));
                        if (c0Var2 != null) {
                            Spannable spannable = c0Var2.f1952b;
                            if (z2) {
                                ((y) charSequence2).b();
                            }
                            return spannable;
                        }
                        if (!z2) {
                            return charSequence2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        if (!z2) {
                            throw th2;
                        }
                        ((y) charSequence2).b();
                        throw th2;
                    }
                } catch (Throwable th5) {
                    charSequence2 = charSequence;
                    th2 = th5;
                }
            }
            ((y) charSequence2).b();
            return charSequence2;
        } catch (Throwable th6) {
            th2 = th6;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th2;
        }
        ((y) charSequence2).b();
        throw th2;
    }

    public final void g(h hVar) {
        s5.r.e(hVar, "initCallback cannot be null");
        this.f1960a.writeLock().lock();
        try {
            if (this.f1962c == 1 || this.f1962c == 2) {
                this.f1963d.post(new b3.a(Arrays.asList(hVar), this.f1962c, (Throwable) null));
            } else {
                this.f1961b.add(hVar);
            }
        } finally {
            this.f1960a.writeLock().unlock();
        }
    }

    public final void h(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        f fVar = this.f1964e;
        fVar.getClass();
        Bundle bundle = editorInfo.extras;
        c4.b bVar = (c4.b) ((ic.v) fVar.f1957b).f23813b;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f2966d).getInt(iA + bVar.f2963a) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}

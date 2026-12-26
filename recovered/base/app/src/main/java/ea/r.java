package ea;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import v7.l1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements s9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20808b;

    public void a(StringBuilder sb2, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb2.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f20808b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb2.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public String toString() {
        switch (this.f20807a) {
            case 3:
                return this.f20808b;
            case 4:
                return l.c.m(new StringBuilder("<"), this.f20808b, '>');
            default:
                return super.toString();
        }
    }

    @Override // s9.c
    public Object zza() {
        HandlerThread handlerThread = new HandlerThread(this.f20808b, 10);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    public /* synthetic */ r(String str, int i4) {
        this.f20807a = i4;
        this.f20808b = str;
    }

    public r(l1 l1Var) {
        String strZze;
        this.f20807a = 3;
        try {
            strZze = l1Var.zze();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
            strZze = null;
        }
        this.f20808b = strZze;
    }
}

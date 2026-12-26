package le;

import com.google.android.gms.internal.ads.mv0;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import je.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f26629f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kj.e f26630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f26631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public mv0 f26633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26634e;

    static {
        mv0 mv0Var = new mv0(1);
        a aVar = new a();
        aVar.f26630a = new kj.e(8);
        aVar.f26633d = mv0Var;
        f26629f = aVar;
    }

    @Override // le.d
    public final void a(boolean z2) {
        if (!this.f26634e && z2) {
            this.f26630a.getClass();
            Date date = new Date();
            Date date2 = this.f26631b;
            if (date2 == null || date.after(date2)) {
                this.f26631b = date;
                if (this.f26632c) {
                    Iterator it = Collections.unmodifiableCollection(c.f26636c.f26638b).iterator();
                    while (it.hasNext()) {
                        ne.a aVar = ((j) it.next()).f25007e;
                        Date date3 = this.f26631b;
                        aVar.a(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f26634e = z2;
    }
}

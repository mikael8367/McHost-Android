package j2;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import h2.b;
import i2.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24815a = new a();

    public final Object a(b bVar) {
        ArrayList arrayList = new ArrayList(n.T(bVar, 10));
        Iterator it = bVar.f23074a.iterator();
        while (it.hasNext()) {
            arrayList.add((Locale) ((h2.a) it.next()).f23073a.f31512a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(d dVar, b bVar) {
        ArrayList arrayList = new ArrayList(n.T(bVar, 10));
        Iterator it = bVar.f23074a.iterator();
        while (it.hasNext()) {
            arrayList.add((Locale) ((h2.a) it.next()).f23073a.f31512a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        dVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}

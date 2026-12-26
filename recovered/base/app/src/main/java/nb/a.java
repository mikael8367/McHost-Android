package nb;

import android.os.Build;
import android.util.Log;
import b2.j;
import cf.ph;
import ci.f;
import com.google.android.gms.internal.consent_sdk.d;
import hb.g;
import hb.i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import kb.q2;
import kb.t0;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f28434e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f28435f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final lb.c f28436g = new lb.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f28437h = new j(5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f28438i = new g(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f28439a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f28440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f28441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f28442d;

    public a(c cVar, d dVar, i iVar) {
        this.f28440b = cVar;
        this.f28441c = dVar;
        this.f28442d = iVar;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String f(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i4 = fileInputStream.read(bArr);
                if (i4 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f28434e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i4);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void g(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f28434e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final q2 a(String str, t0 t0Var) {
        String str2 = t0Var.f25837b;
        if (Build.VERSION.SDK_INT >= 37) {
            return (str2.equals("crash") || str2.equals("ndk-crash")) ? (q2) Optional.of(this.f28440b.h(str, "profiling-manager-info")).filter(new f(2)).flatMap(new hb.j(8)).map(new ph(t0Var, 2)).orElse(t0Var) : t0Var;
        }
        return t0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        c cVar = this.f28440b;
        arrayList.addAll(c.n(((File) cVar.f28449f).listFiles()));
        arrayList.addAll(c.n(((File) cVar.C).listFiles()));
        j jVar = f28437h;
        Collections.sort(arrayList, jVar);
        List listN = c.n(((File) cVar.f28448e).listFiles());
        Collections.sort(listN, jVar);
        arrayList.addAll(listN);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(c.n(((File) this.f28440b.f28447d).list())).descendingSet();
    }

    public final void e(q2 q2Var, String str, boolean z2) {
        c cVar = this.f28440b;
        int i4 = this.f28441c.b().f29896a.f12355b;
        f28436g.getClass();
        try {
            g(cVar.h(str, f0.o("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f28439a.getAndIncrement())), z2 ? "_" : "")), lb.c.f26604a.e(q2Var));
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e10);
        }
        g gVar = new g(4);
        cVar.getClass();
        File file = new File((File) cVar.f28447d, str);
        file.mkdirs();
        List<File> listN = c.n(file.listFiles(gVar));
        Collections.sort(listN, new j(6));
        int size = listN.size();
        for (File file2 : listN) {
            if (size <= i4) {
                return;
            }
            c.m(file2);
            size--;
        }
    }
}

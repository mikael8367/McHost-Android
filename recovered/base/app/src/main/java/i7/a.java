package i7;

import a6.j;
import a7.g;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import d7.h;
import d7.i;
import hb.f;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.logging.Logger;
import s5.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f23671e;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f23667a = i4;
        this.f23668b = obj;
        this.f23669c = obj2;
        this.f23670d = obj3;
        this.f23671e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f23667a) {
            case 0:
                b bVar = (b) this.f23668b;
                i iVar = (i) this.f23669c;
                String str = iVar.f19455a;
                g gVar = (g) this.f23670d;
                h hVar = (h) this.f23671e;
                bVar.getClass();
                Logger logger = b.f23672f;
                try {
                    e7.g gVarA = bVar.f23675c.a(str);
                    if (gVarA == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        gVar.b(new IllegalArgumentException(str2));
                    } else {
                        ((k7.i) bVar.f23677e).m0(new ad.b(1, bVar, iVar, ((b7.d) gVarA).a(hVar)));
                        gVar.b(null);
                    }
                    return;
                } catch (Exception e10) {
                    logger.warning("Error scheduling event " + e10.getMessage());
                    gVar.b(e10);
                    return;
                }
            case 1:
                nb.c cVar = (nb.c) this.f23668b;
                String str3 = (String) this.f23669c;
                Map map = (Map) this.f23670d;
                List list = (List) this.f23671e;
                jb.h hVar2 = (jb.h) cVar.f28445b;
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) cVar.C;
                if (((String) atomicMarkableReference.getReference()) != null) {
                    String str4 = (String) atomicMarkableReference.getReference();
                    File fileH = hVar2.f24931a.h(str3, "user-data");
                    BufferedWriter bufferedWriter = null;
                    try {
                        try {
                            jb.g gVar2 = new jb.g();
                            gVar2.put("userId", str4);
                            String string = gVar2.toString();
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileH), jb.h.f24930b));
                            try {
                                bufferedWriter2.write(string);
                                bufferedWriter2.flush();
                                f.b(bufferedWriter2, "Failed to close user metadata file.");
                            } catch (Exception e11) {
                                e = e11;
                                bufferedWriter = bufferedWriter2;
                                Log.w("FirebaseCrashlytics", "Error serializing user metadata.", e);
                                f.b(bufferedWriter, "Failed to close user metadata file.");
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedWriter = bufferedWriter2;
                                f.b(bufferedWriter, "Failed to close user metadata file.");
                                throw th;
                            }
                        } catch (Exception e12) {
                            e = e12;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (!map.isEmpty()) {
                    hVar2.h(str3, map, false);
                }
                if (list.isEmpty()) {
                    return;
                }
                hVar2.i(str3, list);
                return;
            default:
                List list2 = (List) this.f23668b;
                j jVar = (j) this.f23669c;
                r5.b bVar2 = (r5.b) this.f23670d;
                WorkDatabase workDatabase = (WorkDatabase) this.f23671e;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).c(jVar.f195a);
                }
                s5.g.b(bVar2, workDatabase, list2);
                return;
        }
    }
}

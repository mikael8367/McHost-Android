package cf;

import android.system.Os;
import android.util.Log;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.di.ServicesRegistry;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oj implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4529a;

    public /* synthetic */ oj(int i4) {
        this.f4529a = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        Object objI;
        Object objI2;
        int i4 = this.f4529a;
        vf.r rVar = vf.r.f34459a;
        boolean z2 = false;
        switch (i4) {
            case 0:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 1:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 2:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 3:
                return Boolean.valueOf(((ZipEntry) obj).isDirectory());
            case 4:
                File it = (File) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return Boolean.valueOf(it.isFile());
            case 5:
                return FullScreenWebViewDisplay.onCreate$lambda$8((d.r) obj);
            case 6:
                return UniversalRequestDataStoreProvider.createDataStore$lambda$2((w3.b) obj);
            case 7:
                return ServiceProvider.initialize$lambda$246((ServicesRegistry) obj);
            case 8:
                w3.b ex = (w3.b) obj;
                kotlin.jvm.internal.m.f(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ex);
                return gd.h.f22254b;
            case 9:
                kotlin.jvm.internal.m.f((String) obj, "it");
                return rVar;
            case 10:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return Boolean.valueOf(!sg.k.s0(it2));
            case 11:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                return sg.k.G0(it3, new char[]{'\t'}, 6);
            case 12:
                List it4 = (List) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                if (it4.size() == 3 && sg.r.Y((String) it4.get(1), "net.java.dev.jna:jna:", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 13:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 14:
                try {
                    objI = new File(Os.readlink("/proc/" + ((Integer) obj).intValue() + "/cwd")).getCanonicalPath();
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return (String) (objI instanceof vf.h ? null : objI);
            case 15:
                try {
                    String str = (String) wf.m.n0(1, sg.k.G0(sg.k.V0(sg.k.M0(')', hg.l.A(new File("/proc/" + ((Integer) obj).intValue() + "/stat")), "")).toString(), new char[]{' '}, 6));
                    objI2 = str != null ? sg.r.a0(str) : null;
                    break;
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                return (Integer) (objI2 instanceof vf.h ? null : objI2);
            case 16:
                kotlin.jvm.internal.m.f((List) obj, "it");
                return Boolean.TRUE;
            case 17:
                kotlin.jvm.internal.m.f((List) obj, "it");
                return Boolean.TRUE;
            case 18:
                return ((ZipEntry) obj).getName();
            case 19:
                String str2 = (String) obj;
                kotlin.jvm.internal.m.c(str2);
                if (sg.r.Y(str2, "org/sqlite/", false) && sg.r.P(str2, ".class", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 20:
                return ((ZipEntry) obj).getName();
            case 21:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 22:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 23:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 24:
                kotlin.jvm.internal.m.f((String) obj, "it");
                return rVar;
            case 25:
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                return Boolean.valueOf(sg.k.e0(line, "] Enabling ", false) || sg.k.e0(line, "Preparing level", false));
            case 26:
                File it5 = (File) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                return Boolean.valueOf(it5.isFile());
            case 27:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 28:
                Byte b14 = (Byte) obj;
                b14.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b14}, 1));
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
        }
    }
}

package df;

import cf.n5;
import cf.th;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f20092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f20093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f20094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20098g;

    public o4(File serverDir) {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        this.f20092a = serverDir;
        this.f20093b = new File(serverDir, ".mchost-pregen-done");
        this.f20094c = new File(serverDir, ".mchost-pregen-started");
        this.f20096e = -1L;
        this.f20097f = -1L;
    }

    public final void a(String str) {
        if (sg.k.e0(str, "[Chunky]", false)) {
            if (sg.k.e0(str, "Task running for", false) || sg.k.e0(str, "Task finished for", false) || sg.k.e0(str, "Task started for", false)) {
                this.f20098g = true;
            }
            if (sg.k.e0(str, "Task finished for", false)) {
                this.f20095d = false;
                hg.l.H(this.f20093b, String.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    public final List b() {
        Object objI;
        String string;
        hg.l.H(this.f20094c, String.valueOf(System.currentTimeMillis()));
        try {
            Properties properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(new File(this.f20092a, "server.properties"));
            try {
                properties.load(fileInputStream);
                fileInputStream.close();
                String property = properties.getProperty("level-name");
                if (property == null || (string = sg.k.V0(property).toString()) == null) {
                    objI = null;
                } else {
                    int length = string.length();
                    objI = string;
                    if (length <= 0) {
                        objI = null;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objI = n5.i(th4);
        }
        String str = (String) (objI instanceof vf.h ? null : objI);
        if (str == null) {
            str = "world";
        }
        return th.F("chunky quiet 300", "chunky world ".concat(str), "chunky spawn", "chunky radius 500", "chunky start");
    }
}

package df;

import cf.th;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f20039a = th.F("-dpaper.ignorejavaversion=", "-djava.home=", "-djava.awt.headless=", "-djava.io.tmpdir=", "-dsun.boot.library.path=", "-djava.library.path=", "-djna.tmpdir=", "-dio.netty.native.workdir=", "-dio.netty.tmpdir=", "-djava.version=", "-djava.runtime.version=", "-djava.vendor=", "-djava.vendor.url=");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f20040b = th.F("-xx:activeprocessorcount=", "-xx:parallelgcthreads=", "-xx:concgcthreads=", "-xx:maxheapsize=", "-xx:initialheapsize=", "-xx:maxram=", "-xx:maxrampercentage=", "-xx:initialrampercentage=", "-xx:minrampercentage=", "-xx:maxmetaspacesize=");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f20041c = th.F("-xx:threadprioritypolicy=", "-xx:allocateprefetchstyle=", "-xx:nmethodsweepactivity=", "-xx:reservedcodecachesize=", "-xx:nonnmethodcodeheapsize=", "-xx:profiledcodeheapsize=", "-xx:nonprofiledcodeheapsize=", "-xx:maxnodelimit=", "-xx:nodelimitfudgefactor=", "-xx:largepagesizeinbytes=", "-xx:largepageheapsizethreshold=", "-xx:allocateheapat=", "-xx:javapriority", "-xx:numa");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f20042d = wf.l.W(new String[]{"-xx:+useg1gc", "-xx:-useg1gc", "-xx:+useparallelgc", "-xx:-useparallelgc", "-xx:+useserialgc", "-xx:-useserialgc", "-xx:+usezgc", "-xx:-usezgc", "-xx:+useshenandoahgc", "-xx:-useshenandoahgc", "-xx:+useepsilongc", "-xx:-useepsilongc"});

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f20043e = wf.l.W(new String[]{"-xx:+unlockdiagnosticvmoptions", "-xx:-unlockdiagnosticvmoptions", "-xx:+alwayspretouch", "-xx:-alwayspretouch", "-xx:+usenuma", "-xx:-usenuma", "-xx:+usevectorcmov", "-xx:-usevectorcmov", "-xx:+perfdisablesharedmem", "-xx:-perfdisablesharedmem", "-xx:+usefastunorderedtimestamps", "-xx:-usefastunorderedtimestamps", "-xx:+usecriticaljavathreadpriority", "-xx:-usecriticaljavathreadpriority", "-xx:+uselargepages", "-xx:-uselargepages", "-xx:+usetransparenthugepages", "-xx:-usetransparenthugepages", "-xx:+uselargepagesinmetaspace", "-xx:-uselargepagesinmetaspace", "-xx:+dontcompilehugemethods", "-xx:-dontcompilehugemethods"});

    public static String[] a(File internalTmp, int i4, int i10, int i11) {
        kotlin.jvm.internal.m.f(internalTmp, "internalTmp");
        String absolutePath = internalTmp.getAbsolutePath();
        int i12 = i4;
        if (i12 < 1) {
            i12 = 1;
        }
        int iN = cf.l3.n(i10, 1, 4);
        int iN2 = cf.l3.n(i11, 1, 2);
        String strE = l.c.e(i12, "-XX:ActiveProcessorCount=");
        String strE2 = l.c.e(iN2, "-Dpaper.remapper.threads=");
        String strH = l.c.h("-Djna.tmpdir=", absolutePath);
        String strH2 = l.c.h("-Dio.netty.native.workdir=", absolutePath);
        String strH3 = l.c.h("-Dio.netty.tmpdir=", absolutePath);
        String strH4 = l.c.h("-Djava.io.tmpdir=", absolutePath);
        String strH5 = l.c.h("-Dspark.tmp-dir=", absolutePath);
        String strE3 = l.c.e(iN, "-XX:ParallelGCThreads=");
        StringBuilder sb2 = new StringBuilder("-XX:ConcGCThreads=");
        int i13 = iN / 2;
        sb2.append(i13 >= 1 ? i13 : 1);
        return new String[]{"-Djava.awt.headless=true", "--sun-misc-unsafe-memory-access=allow", "-XX:+UnlockExperimentalVMOptions", strE, strE2, "-Dpaper.use-project-root-for-remapping=true", "-XX:+ParallelRefProcEnabled", "-XX:MaxGCPauseMillis=200", "--add-exports=java.base/sun.security.util=ALL-UNNAMED", "--add-opens=java.base/java.lang=ALL-UNNAMED", "--add-opens=java.base/java.lang.reflect=ALL-UNNAMED", "--add-opens=java.base/java.security=ALL-UNNAMED", "--add-opens=java.base/java.util=ALL-UNNAMED", "--add-opens=java.base/java.util.jar=ALL-UNNAMED", "-Djna.nosys=true", strH, "-Djoml.nounsafe=true", "-Dio.netty.transport.noNative=true", strH2, strH3, "-Dterminal.jline=false", "-Dterminal.ansi=true", "-Dfile.encoding=UTF-8", strH4, strH5, "-Dpaper.playerconnection.keepalive=true", "-XX:+UseG1GC", strE3, sb2.toString(), "-XX:+UseStringDeduplication"};
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0177 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[LOOP:3: B:80:0x013e->B:131:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:4: B:69:0x011c->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Code duplicated, block: B:87:0x0159  */
    public static h1 b(String str) {
        List list;
        Iterator it;
        List list2;
        Iterator it2;
        ArrayList arrayList = new ArrayList();
        Iterator it3 = sg.k.w0(str).iterator();
        while (true) {
            sg.e eVar = (sg.e) it3;
            if (!eVar.hasNext()) {
                break;
            }
            String str2 = (String) eVar.next();
            if (!sg.r.Y(sg.k.Z0(str2).toString(), "#", false)) {
                StringBuilder sb2 = new StringBuilder();
                int i4 = 0;
                boolean z2 = false;
                Character chValueOf = null;
                while (true) {
                    if (i4 >= str2.length()) {
                        if (z2) {
                            sb2.append('\\');
                        }
                        if (sb2.length() <= 0) {
                            break;
                        }
                        arrayList.add(sb2.toString());
                        sg.o.K(sb2);
                        break;
                    }
                    char cCharAt = str2.charAt(i4);
                    if (z2) {
                        sb2.append(cCharAt);
                        z2 = false;
                    } else if (cCharAt == '\\') {
                        z2 = true;
                    } else if (chValueOf != null && cCharAt == chValueOf.charValue()) {
                        chValueOf = null;
                    } else if (chValueOf == null) {
                        if (cCharAt == '#' && sb2.length() == 0) {
                            break;
                        }
                        if (cCharAt == '\"' || cCharAt == '\'') {
                            chValueOf = Character.valueOf(cCharAt);
                        } else if (!cf.l3.F(cCharAt)) {
                            sb2.append(cCharAt);
                        } else if (sb2.length() > 0) {
                            arrayList.add(sb2.toString());
                            sg.o.K(sb2);
                        }
                    } else {
                        sb2.append(cCharAt);
                    }
                    i4++;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String arg = (String) obj;
            kotlin.jvm.internal.m.f(arg, "arg");
            Locale locale = Locale.US;
            String strC = x8.b.c(locale, "US", arg, locale, "toLowerCase(...)");
            if (!sg.r.Y(strC, "-xmx", false) && !sg.r.Y(strC, "-xms", false) && !sg.r.Y(strC, "-xmn", false)) {
                List list3 = f20039a;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it4 = list3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            list = f20040b;
                            if (list == null && list.isEmpty()) {
                                list2 = f20041c;
                                if (list2 != null) {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (sg.r.Y(strC, (String) it2.next(), false)) {
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    }
                                } else {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (sg.r.Y(strC, (String) it2.next(), false)) {
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        list2 = f20041c;
                                        if (list2 != null || !list2.isEmpty()) {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (sg.r.Y(strC, (String) it2.next(), false)) {
                                                    }
                                                } else if (f20042d.contains(strC) && !f20043e.contains(strC) && !strC.equals("-xx:+unlockexperimentalvmoptions") && !sg.r.Y(strC, "--sun-misc-unsafe-memory-access=", false)) {
                                                    arrayList2.add(arg);
                                                }
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    } else if (sg.r.Y(strC, (String) it.next(), false)) {
                                    }
                                }
                            }
                        } else if (sg.r.Y(strC, (String) it4.next(), false)) {
                        }
                    }
                } else {
                    list = f20040b;
                    if (list == null) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                list2 = f20041c;
                                if (list2 != null) {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (sg.r.Y(strC, (String) it2.next(), false)) {
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    }
                                } else {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (sg.r.Y(strC, (String) it2.next(), false)) {
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    }
                                }
                            } else if (sg.r.Y(strC, (String) it.next(), false)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                list2 = f20041c;
                                if (list2 != null) {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (sg.r.Y(strC, (String) it2.next(), false)) {
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    }
                                } else {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (sg.r.Y(strC, (String) it2.next(), false)) {
                                            }
                                        } else if (f20042d.contains(strC)) {
                                        }
                                    }
                                }
                            } else if (sg.r.Y(strC, (String) it.next(), false)) {
                            }
                        }
                    }
                }
            }
            arrayList3.add(arg);
        }
        return new h1(arrayList2, arrayList3);
    }
}

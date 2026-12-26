package hb;

import android.util.JsonReader;
import android.util.Log;
import cf.ph;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import kb.k0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23281a;

    public /* synthetic */ j(int i4) {
        this.f23281a = i4;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f23281a) {
            case 0:
                String name = ((File) obj).getName();
                name.getClass();
                if (name.equals("trigger-type-anomaly")) {
                    return 8;
                }
                return !name.equals("trigger-type-oom") ? 0 : 7;
            case 1:
                uh.c cVar = (uh.c) obj;
                return IntStream.rangeClosed(cVar.f33635a, cVar.f33636b).boxed();
            case 2:
                final int iIntValue = ((Integer) obj).intValue();
                return Arrays.stream(mi.s.values()).filter(new Predicate() { // from class: mi.r
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ((s) obj2).f28232b.get(iIntValue + 1);
                    }
                });
            case 3:
                return ((mi.s) obj).f28231a;
            case 4:
                return ((mi.l) obj).f28216a;
            case 5:
                Map.Entry entry = (Map.Entry) obj;
                String str = (String) entry.getKey();
                List listSingletonList = Collections.singletonList(str);
                Object obj2 = ((mi.o) entry.getValue()).f28222a;
                return !(obj2 instanceof mi.y) ? Stream.of(listSingletonList) : ((mi.y) obj2).c().stream().map(new ph(str, 1));
            case 6:
                return mi.t.a((List) obj);
            case 7:
                return ((mi.a0) obj).f28187a;
            case 8:
                File file = (File) obj;
                try {
                    lb.c cVar2 = nb.a.f28436g;
                    String strF = nb.a.f(file);
                    cVar2.getClass();
                    try {
                        JsonReader jsonReader = new JsonReader(new StringReader(strF));
                        try {
                            k0 k0VarH = lb.c.h(jsonReader);
                            jsonReader.close();
                            return Optional.of(k0VarH);
                        } catch (Throwable th2) {
                            try {
                                jsonReader.close();
                                break;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (IllegalStateException e10) {
                        throw new IOException(e10);
                    }
                } catch (IOException e11) {
                    Log.w("FirebaseCrashlytics", "Unable to read the Profiling Manager file ", e11);
                    return Optional.empty();
                }
            default:
                return new LinkedList();
        }
    }
}

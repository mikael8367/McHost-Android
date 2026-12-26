package w7;

import android.os.Bundle;
import android.os.IInterface;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface c extends IInterface {
    void endSession(e9.a aVar, String str);

    void open(e9.a aVar, String str, String str2, Bundle bundle, boolean z2, g gVar);

    void prewarm(e9.a aVar, List list, e eVar);
}

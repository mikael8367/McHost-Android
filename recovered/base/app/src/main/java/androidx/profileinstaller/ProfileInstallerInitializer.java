package androidx.profileinstaller;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import l5.b;
import x9.b0;
import z4.d;
import z4.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // l5.b
    public final Object create(Context context) {
        e.a(new d(this, context.getApplicationContext()));
        return new b0(25);
    }

    @Override // l5.b
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}

package h;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.m;
import xc.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22905a;

    public b(String str) {
        this.f22905a = str;
    }

    @Override // h.a
    public final Intent a(Context context, Object obj) {
        String input = (String) obj;
        m.f(input, "input");
        Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.f22905a).putExtra("android.intent.extra.TITLE", input);
        m.e(intentPutExtra, "Intent(Intent.ACTION_CRE…ntent.EXTRA_TITLE, input)");
        return intentPutExtra;
    }

    @Override // h.a
    public final c b(Context context, Object obj) {
        String input = (String) obj;
        m.f(input, "input");
        return null;
    }

    @Override // h.a
    public final Object c(Intent intent, int i4) {
        if (i4 != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}

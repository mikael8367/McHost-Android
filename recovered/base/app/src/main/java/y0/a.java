package y0;

import android.view.autofill.AutofillManager;
import t1.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f36380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f36381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f36382c;

    public a(s sVar, f fVar) {
        this.f36380a = sVar;
        this.f36381b = fVar;
        AutofillManager autofillManager = (AutofillManager) sVar.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f36382c = autofillManager;
        sVar.setImportantForAutofill(1);
    }
}

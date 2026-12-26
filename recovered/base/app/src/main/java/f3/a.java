package f3;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f21575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21576c;

    public a(int i4, c cVar, int i10) {
        this.f21574a = i4;
        this.f21575b = cVar;
        this.f21576c = i10;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f21574a);
        this.f21575b.f21586a.performAction(this.f21576c, bundle);
    }
}

package h4;

import android.view.ViewGroup;
import g4.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f23101b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m fragment, ViewGroup viewGroup, int i4) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        switch (i4) {
            case 1:
                kotlin.jvm.internal.m.f(fragment, "fragment");
                super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
                this.f23101b = viewGroup;
                break;
            default:
                this.f23101b = viewGroup;
                break;
        }
    }
}

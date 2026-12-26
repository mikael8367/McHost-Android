package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements FieldSet$FieldDescriptorLite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Internal.EnumLiteMap f18413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WireFormat.FieldType f18415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18417e;

    public c2(Internal.EnumLiteMap enumLiteMap, int i4, WireFormat.FieldType fieldType, boolean z2, boolean z8) {
        this.f18413a = enumLiteMap;
        this.f18414b = i4;
        this.f18415c = fieldType;
        this.f18416d = z2;
        this.f18417e = z8;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f18414b - ((c2) obj).f18414b;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final Internal.EnumLiteMap getEnumType() {
        return this.f18413a;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final WireFormat.JavaType getLiteJavaType() {
        return this.f18415c.getJavaType();
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final WireFormat.FieldType getLiteType() {
        return this.f18415c;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final int getNumber() {
        return this.f18414b;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite) {
        return ((GeneratedMessageLite.Builder) builder).mergeFrom((GeneratedMessageLite) messageLite);
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final boolean isPacked() {
        return this.f18417e;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public final boolean isRepeated() {
        return this.f18416d;
    }
}

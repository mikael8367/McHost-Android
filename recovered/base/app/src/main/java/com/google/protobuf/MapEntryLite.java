package com.google.protobuf;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class MapEntryLite<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final x2 metadata;
    private final V value;

    private MapEntryLite(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v2) {
        this.metadata = new x2(fieldType, k10, fieldType2, v2);
        this.key = k10;
        this.value = v2;
    }

    public static <K, V> int computeSerializedSize(x2 x2Var, K k10, V v2) {
        return v1.c(x2Var.f18646c, 2, v2) + v1.c(x2Var.f18644a, 1, k10);
    }

    public static <K, V> MapEntryLite<K, V> newDefaultInstance(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v2) {
        return new MapEntryLite<>(fieldType, k10, fieldType2, v2);
    }

    public static <T> T parseField(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, WireFormat.FieldType fieldType, T t10) {
        int i4 = w2.f18616a[fieldType.ordinal()];
        if (i4 == 1) {
            MessageLite.Builder builder = ((MessageLite) t10).toBuilder();
            codedInputStream.readMessage(builder, extensionRegistryLite);
            return (T) builder.buildPartial();
        }
        if (i4 == 2) {
            return (T) Integer.valueOf(codedInputStream.readEnum());
        }
        if (i4 == 3) {
            throw new RuntimeException("Groups are not allowed in maps.");
        }
        v1 v1Var = v1.f18592d;
        return (T) WireFormat.readPrimitiveField(codedInputStream, fieldType, k5.f18524b);
    }

    public static <K, V> void writeTo(CodedOutputStream codedOutputStream, x2 x2Var, K k10, V v2) {
        v1.r(codedOutputStream, x2Var.f18644a, 1, k10);
        v1.r(codedOutputStream, x2Var.f18646c, 2, v2);
    }

    public int computeMessageSize(int i4, K k10, V v2) {
        return CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, k10, v2)) + CodedOutputStream.computeTagSize(i4);
    }

    public K getKey() {
        return this.key;
    }

    public x2 getMetadata() {
        return this.metadata;
    }

    public V getValue() {
        return this.value;
    }

    public Map.Entry<K, V> parseEntry(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return parseEntry(byteString.newCodedInput(), this.metadata, extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(MapFieldLite<K, V> mapFieldLite, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
        x2 x2Var = this.metadata;
        Object field = x2Var.f18645b;
        Object field2 = x2Var.f18647d;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, this.metadata.f18644a.getWireType())) {
                field = parseField(codedInputStream, extensionRegistryLite, this.metadata.f18644a, field);
            } else if (tag == WireFormat.makeTag(2, this.metadata.f18646c.getWireType())) {
                field2 = parseField(codedInputStream, extensionRegistryLite, this.metadata.f18646c, field2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        codedInputStream.checkLastTagWas(0);
        codedInputStream.popLimit(iPushLimit);
        mapFieldLite.put(field, field2);
    }

    public void serializeTo(CodedOutputStream codedOutputStream, int i4, K k10, V v2) {
        codedOutputStream.writeTag(i4, 2);
        codedOutputStream.writeUInt32NoTag(computeSerializedSize(this.metadata, k10, v2));
        writeTo(codedOutputStream, this.metadata, k10, v2);
    }

    public static <K, V> Map.Entry<K, V> parseEntry(CodedInputStream codedInputStream, x2 x2Var, ExtensionRegistryLite extensionRegistryLite) {
        Object field = x2Var.f18645b;
        WireFormat.FieldType fieldType = x2Var.f18646c;
        WireFormat.FieldType fieldType2 = x2Var.f18644a;
        Object field2 = x2Var.f18647d;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, fieldType2.getWireType())) {
                field = parseField(codedInputStream, extensionRegistryLite, fieldType2, field);
            } else if (tag == WireFormat.makeTag(2, fieldType.getWireType())) {
                field2 = parseField(codedInputStream, extensionRegistryLite, fieldType, field2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(field, field2);
    }

    private MapEntryLite(x2 x2Var, K k10, V v2) {
        this.metadata = x2Var;
        this.key = k10;
        this.value = v2;
    }
}

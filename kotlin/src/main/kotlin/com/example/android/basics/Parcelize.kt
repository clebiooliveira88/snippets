/*
 * Copyright 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:OptIn(kotlinx.parcelize.Experimental::class)

package com.example.android.basics

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parceler
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue
import kotlinx.parcelize.TypeParceler
import kotlinx.parcelize.WriteWith
import kotlinx.parcelize.DataClass
import kotlinx.parcelize.parcelableCreator

// [START android_kotlin_parcelize_basic]

@Parcelize
class User(val firstName: String, val lastName: String, val age: Int): Parcelable
// [END android_kotlin_parcelize_basic]

// [START android_kotlin_parcelize_companion]
@Parcelize
data class UserCompanion(val firstName: String, val lastName: String, val age: Int) : Parcelable {
    private companion object : Parceler<UserCompanion> {
        override fun UserCompanion.write(parcel: Parcel, flags: Int) {
            // Custom write implementation
        }

        override fun create(parcel: Parcel): UserCompanion {
            // Custom read implementation
            return UserCompanion("", "", 0)
        }
    }
}
// [END android_kotlin_parcelize_companion]

// [START android_kotlin_parcelize_custom_parceler]
class ExternalClass(val value: Int)

object ExternalClassParceler : Parceler<ExternalClass> {
    override fun create(parcel: Parcel) = ExternalClass(parcel.readInt())

    override fun ExternalClass.write(parcel: Parcel, flags: Int) {
        parcel.writeInt(value)
    }
}
// [END android_kotlin_parcelize_custom_parceler]

// [START android_kotlin_parcelize_type_parceler]
// Class-local parceler
@Parcelize
@TypeParceler<ExternalClass, ExternalClassParceler>()
class MyClass(val external: ExternalClass) : Parcelable

// Property-local parceler
@Parcelize
class MyClass2(@TypeParceler<ExternalClass, ExternalClassParceler>() val external: ExternalClass) : Parcelable

// Type-local parceler
@Parcelize
class MyClass3(val external: @WriteWith<ExternalClassParceler>() ExternalClass) : Parcelable
// [END android_kotlin_parcelize_type_parceler]

// [START android_kotlin_parcelize_creator]

fun userFromParcel(parcel: Parcel): User {
    return parcelableCreator<User>().createFromParcel(parcel)
}
// [END android_kotlin_parcelize_creator]

// [START android_kotlin_parcelize_ignored]
@Parcelize
class MyClassIgnored(
    val include: String,
    // Don't serialize this property
    @IgnoredOnParcel val ignore: String = "default"
): Parcelable {
    // Silence a warning
    @IgnoredOnParcel
    val computed: String = include + ignore
}
// [END android_kotlin_parcelize_ignored]

// [START android_kotlin_parcelize_rawvalue]
@Parcelize
class MyClassRaw(val external: @RawValue ExternalClass): Parcelable
// [END android_kotlin_parcelize_rawvalue]

// [START android_kotlin_parcelize_sealed]
@Parcelize
sealed class SealedClass: Parcelable {
    class A(val a: String): SealedClass()
    class B(val b: Int): SealedClass()
}

@Parcelize
class MyClassSealed(val a: SealedClass.A, val b: SealedClass.B, val c: SealedClass): Parcelable
// [END android_kotlin_parcelize_sealed]


// [START android_kotlin_parcelize_dataclass]

data class C(val a: Int, val b: String)

@Parcelize
class P(val c: @DataClass C) : Parcelable
// [END android_kotlin_parcelize_dataclass]

// [START android_kotlin_parcelize_dataclass_kmp]
// Common code:
data class MyData(val x: String, val y: MoreData)
data class MoreData(val a: String, val b: Int)

// Platform code:
@OptIn(kotlinx.parcelize.Experimental::class)
@Parcelize
class DataWrapper(val wrapped: @DataClass MyData): Parcelable
// [END android_kotlin_parcelize_dataclass_kmp]

// [START android_kotlin_parcelize_override]
// base parcelize
@Parcelize
open class Base(open val s: String): Parcelable

@Parcelize
class Derived(
    val x: Int,
    // all arguments have to be `val` or `var` so we need to override
    // to not introduce new property name
    override val s: String
): Base(s)
// [END android_kotlin_parcelize_override]

// [START android_kotlin_parcelize_no_val_var]
// experimental code generation enabled
@Parcelize
open class BaseExp(val s: String): Parcelable

@Parcelize
class DerivedExp(val x: Int, s: String): BaseExp(s)
// [END android_kotlin_parcelize_no_val_var]

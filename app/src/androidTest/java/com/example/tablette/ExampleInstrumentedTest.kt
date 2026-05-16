package com.example.tablette

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*

// السؤال 1: إنشاء فئة Tablette مع خصائصها
// ===================================================================

class Tablette(
    val id: Int,              // المعرف الفريد للجهاز اللوحي
    val marque: String,       // марка الجهاز (مثل Samsung, Apple)
    val modele: String,       // طراز الجهاز
    val prix: Double,         // سعر الجهاز
    val quantite: Int         // الكمية المتوفرة
)

// السؤال 2: إنشاء فئة BureauVente مع خصائصها و3 دوال
// ===================================================================

class BureauVente(
    val nom: String,                  // اسم مكتب البيع
    val adresse: String,              // عنوان المكتب
    val listTablettes: MutableList<Tablette>  // قائمة الأجهزة اللوحية في المكتب
) {

    // الدالة الأولى: ajouterTablette (إضافة جهاز لوحي)
    // ===================================================================
    fun ajouterTablette(tablette: Tablette) {
        listTablettes.add(tablette)   // نستخدم دالة add() لإضافة العنصر للقائمة [[10]]
    }

    // الدالة الثانية: rechercherTablette (البحث عن جهاز لوحي)
    // ===================================================================
    fun rechercherTablette(id: Int): Tablette? {
        // نستخدم دالة find() للبحث عن أول عنصر يطابق المعرف المطلوب [[13]]
        return listTablettes.find { it.id == id }
    }

    // الدالة الثالثة: supprimerTablette (حذف جهاز لوحي)
    // ===================================================================
    fun supprimerTablette(id: Int): Boolean {
        // نبحث عن الجهاز بالمعرف ثم نحذفه
        val tablette = rechercherTablette(id)
        return if (tablette != null) {
            listTablettes.remove(tablette)  // نستخدم remove() للحذف [[11]]
            true    // تم الحذف بنجاح
        } else {
            false   // الجهاز غير موجود
        }
    }
}

// ===================================================================
// مثال على الاستخدام (للتجربة فقط):
/*
fun main() {
    // إنشاء بعض الأجهزة اللوحية
    val t1 = Tablette(1, "Samsung", "Galaxy Tab S7", 899.99, 10)
    val t2 = Tablette(2, "Apple", "iPad Pro", 1099.99, 5)

    // إنشاء مكتب بيع
    val bureau = BureauVente("المكتب الرئيسي", "الدار البيضاء", mutableListOf())

    // إضافة أجهزة
    bureau.ajouterTablette(t1)
    bureau.ajouterTablette(t2)

    // بحث عن جهاز
    val resultat = bureau.rechercherTablette(1)
    println("الجهاز encontrado: ${resultat?.modele}")

    // حذف جهاز
    val supprime = bureau.supprimerTablette(1)
    println("تم الحذف: $supprime")
}
*/
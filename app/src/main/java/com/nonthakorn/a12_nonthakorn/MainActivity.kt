package com.nonthakorn.a12_nonthakorn

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. หาตัว RecyclerView จาก XML
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView )

        // กำหนด LayoutManager ให้เป็นแบบแนวตั้ง (Vertical)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 2. เตรียมรายการสินค้าอย่างน้อย 5 รายการ
        // หมายเหตุ: R.drawable.xxx คือรูปภาพที่คุณต้องมีในโฟลเดอร์ res/drawable
        val productList = listOf(
            Product("ram 32gb", "1,500", R.drawable.ram),
            Product("HDD Smartwatch", "3,200", R.drawable.hdd),
            Product("POS", "990", R.drawable.pos),
            Product("Ram 16gb", "1,250", R.drawable.ram),
            Product("GPU", "2,800", R.drawable.gpu)
        )

        // 3. เรียกใช้ Adapter และจัดการเหตุการณ์เมื่อคลิก (ข้อ 3 ของโจทย์)
        val adapter = ProductAdapter(productList) { product ->
            // เมื่อคลิกที่รายการสินค้า ให้แสดงชื่อของสินค้าที่เลือก
            Toast.makeText(this, "คุณเลือกสินค้า: ${product.name}", Toast.LENGTH_SHORT).show()
        }

        // เชื่อมต่อ Adapter เข้ากับ RecyclerView
        recyclerView.adapter = adapter
    }
}
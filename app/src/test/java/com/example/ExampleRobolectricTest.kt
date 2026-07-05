package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.UserAddress
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Address Ledger", appName)
  }

  @Test
  fun `user address entity stores values correctly`() {
    val address = UserAddress(id = 1, name = "Alice Mitchell", address = "123 Maple St")
    assertEquals("Alice Mitchell", address.name)
    assertEquals("123 Maple St", address.address)
    assertEquals(1, address.id)
  }
}

package com.papercut.myapplication.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.papercut.myapplication.R
import com.papercut.myapplication.databinding.ItemBookingBinding
import com.papercut.myapplication.domain.BookingWithCar

class BookingAdapter(
    private var bookings: List<BookingWithCar>,
    private val isAdmin: Boolean,
    private val onCancelClick: (Long) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    inner class BookingViewHolder(val binding: ItemBookingBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: BookingWithCar) {
            binding.tvCarName.text = item.car.name
            binding.tvDates.text = "${item.booking.startDate} to ${item.booking.endDate}"
            binding.tvTotalPrice.text = "$${item.booking.totalPrice}"
            binding.chipStatus.text = item.booking.status

            if (isAdmin) {
                binding.tvUserName.visibility = View.VISIBLE
                binding.tvUserName.text = "Booked by: ${item.userName}"
            } else {
                binding.tvUserName.visibility = View.GONE
            }

            if (item.booking.status.equals("Confirmed", ignoreCase = true)) {
                binding.chipStatus.setChipBackgroundColorResource(R.color.success)
                binding.btnCancel.visibility = View.VISIBLE
            } else {
                binding.chipStatus.setChipBackgroundColorResource(R.color.text_secondary)
                binding.btnCancel.visibility = View.GONE
            }

            binding.btnCancel.setOnClickListener {
                onCancelClick(item.booking.id)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemBookingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        holder.bind(bookings[position])
    }

    override fun getItemCount(): Int = bookings.size

    fun updateData(newBookings: List<BookingWithCar>) {
        bookings = newBookings
        notifyDataSetChanged()
    }
}

package com.example.guardianshield;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LeaveAdapter extends RecyclerView.Adapter<LeaveAdapter.LeaveViewHolder> {

    private List<Leave> leaveList;

    public LeaveAdapter(List<Leave> leaveList) {
        this.leaveList = leaveList;
    }

    @NonNull
    @Override
    public LeaveViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leave, parent, false);
        return new LeaveViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LeaveViewHolder holder, int position) {
        Leave leave = leaveList.get(position);
        holder.tvLeaveDates.setText("Date: " + leave.getDateFrom() + " to " + leave.getDateTo());
        holder.tvLeaveType.setText("Type: " + leave.getTypeOfLeave());
        holder.tvLeaveReason.setText("Reason: " + leave.getReason());
        holder.tvLeaveStatus.setText("Status: " + leave.getStatus());
    }

    @Override
    public int getItemCount() {
        return leaveList.size();
    }

    static class LeaveViewHolder extends RecyclerView.ViewHolder {
        TextView tvLeaveDates, tvLeaveType, tvLeaveReason, tvLeaveStatus;

        public LeaveViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLeaveDates = itemView.findViewById(R.id.tvLeaveDates);
            tvLeaveType = itemView.findViewById(R.id.tvLeaveType);
            tvLeaveReason = itemView.findViewById(R.id.tvLeaveReason);
            tvLeaveStatus = itemView.findViewById(R.id.tvLeaveStatus);
        }
    }
}

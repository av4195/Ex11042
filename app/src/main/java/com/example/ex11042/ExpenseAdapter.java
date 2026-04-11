package com.example.ex11042;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/**
 *
 * <p>
 * Adapter class for the RecyclerView to display expense items.
 */
public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<expenc> expenseList;
    private OnItemLongClickListener longClickListener;

    /**
     * Interface for handling long click events on items.
     */
    public interface OnItemLongClickListener {
        void onItemLongClick(int position);
    }

    /**
     * Sets the long click listener for the adapter.
     * @param listener The listener to be notified.
     */
    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    /**
     * Constructor for the ExpenseAdapter.
     * @param expenseList The list of expenses to display.
     */
    public ExpenseAdapter(List<expenc> expenseList) {
        this.expenseList = expenseList;
    }

    /**
     * Called when RecyclerView needs a new ViewHolder of the given type to represent an item.
     * @param parent The ViewGroup into which the new View will be added.
     * @param viewType The view type of the new View.
     * @return A new ExpenseViewHolder.
     */
    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expense_item, parent, false);
        return new ExpenseViewHolder(view, longClickListener);
    }

    /**
     * Called by RecyclerView to display the data at the specified position.
     * @param holder The ViewHolder which should be updated.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        expenc expense = expenseList.get(position);
        holder.tvDescription.setText(expense.getDescription());
        holder.tvAmount.setText(String.valueOf(expense.getAmount()));
        holder.tvCategory.setText(expense.getCategory());
        holder.tvDate.setText(expense.getDate());
    }

    /**
     * @return the total number of items in the data set held by the adapter.
     */
    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    /**
     * ViewHolder class for individual expense items.
     */
    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView tvDescription, tvAmount, tvCategory, tvDate;

        /**
         * Constructor for the ViewHolder.
         * @param itemView The view of the item.
         * @param listener The long click listener.
         */
        public ExpenseViewHolder(@NonNull View itemView, OnItemLongClickListener listener) {
            super(itemView);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDate = itemView.findViewById(R.id.tvDate);

            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onItemLongClick(position);
                        return true;
                    }
                }
                return false;
            });
        }
    }
}

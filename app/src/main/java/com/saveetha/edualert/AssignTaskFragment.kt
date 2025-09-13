import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import com.saveetha.edualert.R
import java.util.*

class AssignTaskFragment : Fragment() {

    private lateinit var etTaskTitle: EditText
    private lateinit var etTaskDescription: EditText
    private lateinit var etDeadline: EditText
    private lateinit var btnAssignTask: Button
    private lateinit var btnClear: Button
    private lateinit var imgCalendar: ImageView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_assign_task, container, false)

        etTaskTitle = view.findViewById(R.id.etTaskTitle)
        etTaskDescription = view.findViewById(R.id.etTaskDescription)
        etDeadline = view.findViewById(R.id.etDeadline)
        btnAssignTask = view.findViewById(R.id.btnAssignTask)
        btnClear = view.findViewById(R.id.btnClear)
        imgCalendar = view.findViewById(R.id.imgCalendar)

        // Date picker for deadline
        imgCalendar.setOnClickListener {
            showDatePicker()
        }

        etDeadline.setOnClickListener {
            showDatePicker()
        }

        // Handle Assign Task
        btnAssignTask.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            val description = etTaskDescription.text.toString().trim()
            val deadline = etDeadline.text.toString().trim()

            if (title.isEmpty() || description.isEmpty() || deadline.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                // Send data to backend here (e.g., using Retrofit or Volley)
                Toast.makeText(requireContext(), "Task Assigned", Toast.LENGTH_SHORT).show()

                // Clear fields after submission
                clearFields()
            }
        }

        // Clear button logic
        btnClear.setOnClickListener {
            clearFields()
        }

        return view
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, y, m, d ->
            val selectedDate = String.format("%04d-%02d-%02d", y, m + 1, d)
            etDeadline.setText(selectedDate)
        }, year, month, day)

        datePickerDialog.show()
    }

    private fun clearFields() {
        etTaskTitle.text.clear()
        etTaskDescription.text.clear()
        etDeadline.text.clear()
    }
}

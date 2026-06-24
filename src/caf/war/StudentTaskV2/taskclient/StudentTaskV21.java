package caf.war.StudentTaskV2.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Task Client bean for 'Student Task V2' task.
 */
@ManagedBean(name = "StudentTaskV21")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class StudentTaskV21 extends com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended {

	private static final long serialVersionUID = 3453644306816236544L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";

	/**
	 * Default constructor
	 */
	public StudentTaskV21() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 1747945566970437632L;
		
		private caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Student_Data student_Data = null;

		private caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Task_Data task_Data = null;

		private java.lang.String workflow;

		public static String[][] FIELD_NAMES = new String[][] {{"student_Data", "Student_Data"},{"task_Data", "Task_Data"},{"workflow", "workflow"},{"attendanceDataRecID", "attendanceDataRecID"},
		};

		private java.lang.String attendanceDataRecID;

		public static final String[] INPUTS = new String[] {"student_Data", "task_Data", "workflow", "attendanceDataRecID", };

		public static final String[] OUTPUTS = new String[] {"student_Data", "task_Data", "workflow", "attendanceDataRecID", };

		public TaskData() {
		}

		public caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Student_Data getStudent_Data()  {
			if (student_Data == null) {
				student_Data = new caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Student_Data();
			}
			return student_Data;
		}

		public void setStudent_Data(caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Student_Data student_Data)  {
			this.student_Data = student_Data;
		}

		public caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Task_Data getTask_Data()  {
			if (task_Data == null) {
				task_Data = new caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Task_Data();
			}
			return task_Data;
		}

		public void setTask_Data(caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Task_Data task_Data)  {
			this.task_Data = task_Data;
		}

		public java.lang.String getWorkflow()  {
			
			return workflow;
		}

		public void setWorkflow(java.lang.String workflow)  {
			this.workflow = workflow;
		}

		public java.lang.String getAttendanceDataRecID()  {
			
			return attendanceDataRecID;
		}

		public void setAttendanceDataRecID(java.lang.String attendanceDataRecID)  {
			this.attendanceDataRecID = attendanceDataRecID;
		}
		
	}
	
	/**
	 * Return current task data object
	 * @return current task data
	 */
	public TaskData getTaskData() {
		return (TaskData)getValue(PROPERTY_KEY_TASKDATA);
	}

	/**
	 * Creates new task data object
	 * @return newly created task data object
	 */	
	protected ITaskData newTaskData() throws ContentProviderException {
		return new TaskData();
	}

}
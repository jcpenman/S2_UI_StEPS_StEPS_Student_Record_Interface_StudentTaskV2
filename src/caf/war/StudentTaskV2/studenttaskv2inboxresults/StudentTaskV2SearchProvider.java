package caf.war.StudentTaskV2.studenttaskv2inboxresults;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


/**
 * Task Search bean for 'Student Task V2' task.
 */
@ManagedBean(name = "StudentTaskV2SearchProvider")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class StudentTaskV2SearchProvider extends com.webmethods.caf.faces.data.task.impl.TaskInboxIndexedSearchContentProvider {

	private static final long serialVersionUID = 1686356151059442688L;
    @SuppressWarnings("unused")
	private static final String TASK_TYPE_ID = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";

	public StudentTaskV2SearchProvider() {
		super(); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public caf.war.StudentTaskV2.taskclient.StudentTaskV21.TaskData getTaskData() {
		return (caf.war.StudentTaskV2.taskclient.StudentTaskV21.TaskData)getValue(PROPERTY_TASKDATA);
	}

	/**
	 * Typed custom search query
	 */
	public CustomInboxSearchQuery getSearchQuery() {  
		return (CustomInboxSearchQuery)m_searchQuery;
	}

	/**
	 * Custom inbox search query that can be extended
	 **/
	public class CustomInboxSearchQuery extends com.webmethods.caf.faces.data.task.impl.TaskInboxIndexedSearchContentProvider.InboxSearchQuery {
		private static final long serialVersionUID = 1338539494356802560L;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm studRefNum = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm forenames = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm surname = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm instCode = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm instName = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm crseCode = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm crseName = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm nino = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm slc_ref_no = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm dob = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm sortableDob = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm postCode = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm dateDue = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm sortableDateDue = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm dateReceived = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm sortableDateReceived = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm taskType = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm taskstatus = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm workQueue = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm taskTypeDisplayLabel = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm category = null;
		private com.webmethods.portal.service.task.TaskSearchQueryTerm categoryDisplayLabel = null;
		
		public CustomInboxSearchQuery() {
			super();
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getStudRefNum()  {
			if (studRefNum == null) {
				studRefNum = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return studRefNum;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getForenames()  {
			if (forenames == null) {
				forenames = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return forenames;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getSurname()  {
			if (surname == null) {
				surname = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return surname;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getInstCode()  {
			if (instCode == null) {
				instCode = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return instCode;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getInstName()  {
			if (instName == null) {
				instName = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return instName;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getCrseCode()  {
			if (crseCode == null) {
				crseCode = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return crseCode;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getCrseName()  {
			if (crseName == null) {
				crseName = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return crseName;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getNino()  {
			if (nino == null) {
				nino = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return nino;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getSlc_ref_no()  {
			if (slc_ref_no == null) {
				slc_ref_no = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return slc_ref_no;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getDob()  {
			if (dob == null) {
				dob = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return dob;
		}
		
		public com.webmethods.portal.service.task.TaskSearchQueryTerm getSortableDob()  {
			if (sortableDob == null) {
				sortableDob = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return sortableDob;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getPostCode()  {
			if (postCode == null) {
				postCode = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return postCode;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getDateDue()  {
			if (dateDue == null) {
				dateDue = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return dateDue;
		}
		
		public com.webmethods.portal.service.task.TaskSearchQueryTerm getSortableDateDue()  {
			if (sortableDateDue == null) {
				sortableDateDue = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return sortableDateDue;
		}


		public com.webmethods.portal.service.task.TaskSearchQueryTerm getDateReceived()  {
			if (dateReceived == null) {
				dateReceived = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return dateReceived;
		}
		
		public com.webmethods.portal.service.task.TaskSearchQueryTerm getSortableDateReceived()  {
			if (sortableDateReceived == null) {
				sortableDateReceived = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return sortableDateReceived;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getTaskType()  {
			if (taskType == null) {
				taskType = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return taskType;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getTaskstatus()  {
			if (taskstatus == null) {
				taskstatus = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return taskstatus;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getWorkQueue()  {
			if (workQueue == null) {
				workQueue = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return workQueue;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getTaskTypeDisplayLabel()  {
			if (taskTypeDisplayLabel == null) {
				taskTypeDisplayLabel = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return taskTypeDisplayLabel;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getCategory()  {
			if (category == null) {
				category = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return category;
		}

		public com.webmethods.portal.service.task.TaskSearchQueryTerm getCategoryDisplayLabel()  {
			if (categoryDisplayLabel == null) {
				categoryDisplayLabel = new com.webmethods.portal.service.task.TaskSearchQueryTerm();
			}
			return categoryDisplayLabel;
		}

	}				

}

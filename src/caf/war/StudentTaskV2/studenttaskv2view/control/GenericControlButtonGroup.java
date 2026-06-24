package caf.war.StudentTaskV2.studenttaskv2view.control;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webmethods.caf.faces.annotations.BeanType;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

/**
 * This bean holds the information for the generic control buttons
 * @author Paddy
 *
 */

@ManagedBean(name = "GenericControlButtonGroup")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GenericControlButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ButtonVisualProperties updateWorkItemCategory = null;
	private static final String[][] UPDATEWORKITEMCATEGORY_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties saveForLater = null;
	private static final String[][] SAVEFORLATER_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties relocateToWorkQueue = null;
	private static final String[][] RELOCATETOWORKQUEUE_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties returnToWorkflow = null;
	private static final String[][] RETURNTOWORKFLOW_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties pend = null;
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties complete = null;
	private static final String[][] COMPLETE_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #B8B9A2";

	/**
     * This method reverts the values of the bean back to default values and propagates the action
     * to any child beans 
     */
    protected void release() {
    	this.getComplete().release();
    	this.getPend().release();
    	this.getRelocateToWorkQueue().release();
    	this.getReturnToWorkflow().release();
    	this.getSaveForLater().release();
    	this.getUpdateWorkItemCategory().release();
    }

	public ButtonVisualProperties getUpdateWorkItemCategory()  {
		if (updateWorkItemCategory == null) {
			updateWorkItemCategory = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(UPDATEWORKITEMCATEGORY_PROPERTY_BINDINGS, updateWorkItemCategory, "updateWorkItemCategory", false, false);
		return updateWorkItemCategory;
	}

	public void setUpdateWorkItemCategory(ButtonVisualProperties updateWorkItemCategory)  {
		this.updateWorkItemCategory = updateWorkItemCategory;
	}

	public ButtonVisualProperties getSaveForLater()  {
		if (saveForLater == null) {
			saveForLater = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(SAVEFORLATER_PROPERTY_BINDINGS, saveForLater, "saveForLater", false, false);
		return saveForLater;
	}

	public void setSaveForLater(ButtonVisualProperties saveForLater)  {
		this.saveForLater = saveForLater;
	}

	public ButtonVisualProperties getRelocateToWorkQueue()  {
		if (relocateToWorkQueue == null) {
			relocateToWorkQueue = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(RELOCATETOWORKQUEUE_PROPERTY_BINDINGS, relocateToWorkQueue, "relocateToWorkQueue", false, false);
		return relocateToWorkQueue;
	}

	public void setRelocateToWorkQueue(ButtonVisualProperties relocateToWorkQueue)  {
		this.relocateToWorkQueue = relocateToWorkQueue;
	}

	public ButtonVisualProperties getReturnToWorkflow()  {
		if (returnToWorkflow == null) {
			returnToWorkflow = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(RETURNTOWORKFLOW_PROPERTY_BINDINGS, returnToWorkflow, "returnToWorkflow", false, false);
		return returnToWorkflow;
	}

	public void setReturnToWorkflow(ButtonVisualProperties returnToWorkflow)  {
		this.returnToWorkflow = returnToWorkflow;
	}

	public ButtonVisualProperties getPend()  {
		if (pend == null) {
			pend = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, pend, "pend", false, false);
		return pend;
	}

	public void setPend(ButtonVisualProperties pend)  {
		this.pend = pend;
	}

	public ButtonVisualProperties getComplete()  {
		if (complete == null) {
			complete = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(COMPLETE_PROPERTY_BINDINGS, complete, "complete", false, false);
		return complete;
	}

	public void setComplete(ButtonVisualProperties complete)  {
		this.complete = complete;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}
const OFFSET = 6;

customElements.define(
  "hover-box",
  class HoverBox extends HTMLElement {
    constructor() {
      super();
      this.getHiddenElementHeight = this.getHiddenElementHeight.bind(this);
      this.showHoverBox = this.showHoverBox.bind(this);
      this.hideHoverBox = this.hideHoverBox.bind(this);

      this.innerHTML = this.getAttribute("html");

      this.hoverTrigger = this.querySelector(".hover-trigger");
      this.hoverContent = this.querySelector(".hover-content");
      this.closeButton = this.querySelector(".close-button");
      this.contentWrapper = this.querySelector(".content-wrapper");
    }

    getHiddenElementHeight() {
      Object.assign(this.hoverContent.style, {
        left: "-99999px",
        display: "block",
        width: "340px",
      });
      this.contentWrapper.style.maxHeight = "250px";
      const rect = this.hoverContent.getBoundingClientRect();
      Object.assign(this.hoverContent.style, {
        left: "0px",
        display: "none",
      });
      return rect;
    }

    showHoverBox() {
      document.querySelectorAll('.hover-content').forEach( elem => elem.style.display = 'none');
      const { height: contentHeight, width: contentWidth } =
        this.getHiddenElementHeight();

      const rect = this.hoverTrigger.getBoundingClientRect();
      const triggerTop = rect.top;
      const triggerLeft = rect.left;
      const triggerBottom = rect.bottom;
      const triggerRight = rect.right;

      let contentTop = 0;
      let contentLeft = 0;
      if (triggerBottom + OFFSET + contentHeight <= window.innerHeight) {
        contentTop = triggerBottom + OFFSET;
      } else {
        contentTop =
          triggerTop - OFFSET - contentHeight < 0
            ? triggerBottom + OFFSET
            : triggerTop - OFFSET - contentHeight;
      }
      if (triggerRight + contentWidth + 40 < window.innerWidth) {
        contentLeft = triggerLeft;
      } else {
        contentLeft =
          triggerRight - contentWidth <= 0 ? 0 : window.innerWidth - contentWidth - 40;
      }

      Object.assign(this.hoverContent.style, {
        left: `${contentLeft}px`,
        top: `${contentTop}px`,
        display: "block",
      });
      if (contentWidth + 40 > window.innerWidth) {
        this.hoverContent.style.setProperty('width', 'calc(100% - 16px)');
      }
      if (contentTop + contentHeight >= window.innerHeight) {
        this.contentWrapper.style.maxHeight =`${window.innerHeight - contentTop - 10}px`;
      }
    }

    hideHoverBox() {
      this.hoverContent.style.display = "none";
    }

    connectedCallback() {
      this.hoverTrigger.addEventListener("click", this.showHoverBox);
      this.hoverTrigger.querySelector('.fc-daygrid-event-dot-link').addEventListener("focus", this.showHoverBox);
      this.closeButton.addEventListener("click", this.hideHoverBox);
    }

    disconnectedCallback() {
      this.hoverTrigger.removeEventListener("click", this.showHoverBox);
      this.hoverTrigger.querySelector('.fc-daygrid-event-dot-link').removeEventListener("focus", this.showHoverBox);
      this.closeButton.removeEventListener("click", this.hideHoverBox);
    }
  }
);

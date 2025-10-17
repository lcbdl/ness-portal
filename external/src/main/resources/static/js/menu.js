jQuery(document).ready(function () {
});

jQuery(document).on('click', '#mobile-nav-toggle', function(){
  jQuery("#mobile-nav").toggle();
  jQuery(this).attr('aria-expanded') === 'true' ? jQuery(this).attr('aria-expanded', 'false') : jQuery(this).attr('aria-expanded', 'true');
});

document.onkeydown = function (evt) {
  evt = evt || window.event;
  var isEscape = false;
  if ("key" in evt) {
      isEscape = (evt.key === "Escape" || evt.key === "Esc");
  } else {
      isEscape = (evt.keyCode === 27);
  }

  // If the ESC button is pressed, hide all the flyout menus.
  if (isEscape) {
      jQuery('.flyout').addClass('hidden');
      jQuery('.flyout-btn').blur();
      jQuery('.flyout-btn').attr('aria-expanded','false');
  }
};

jQuery('.flyout-btn').click(function (e) {
  e.stopPropagation();
  var flyout = jQuery(this).parent().find('.flyout');
  jQuery('.flyout').not(flyout).addClass('hidden');
  jQuery('.flyout-btn').not(jQuery(this)).attr('aria-expanded', 'false');
  flyout.toggleClass('hidden');
  jQuery(this).attr('aria-expanded') === 'true' ? jQuery(this).attr('aria-expanded', 'false') : jQuery(this).attr('aria-expanded', 'true');
  hideOnClickOutside(flyout);
});

window.addEventListener("resize", function() {
  setMenuVisibility();
});

function setMenuVisibility() {
  if (jQuery("#mobile-nav").is(':visible') && window.innerWidth >= 1024) {
    jQuery("#mobile-nav").hide();
    jQuery("#mobile-nav-toggle").attr('aria-expanded', 'false');
  }
}

function hideOnClickOutside(selector) {
  const outsideClickListener = (event) => {
    const $target = jQuery(event.target);
      if (!$target.closest(selector).length && jQuery(selector).is(':visible')) {
        jQuery(selector).addClass('hidden');
        jQuery('.flyout-btn').attr('aria-expanded','false');
        removeClickListener();
        }
      }
      const removeClickListener = () => {
        document.removeEventListener('click', outsideClickListener)
      }
  document.addEventListener('click', outsideClickListener)
}

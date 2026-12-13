package pl.wsb.clockwork.tracking.application;

import pl.wsb.clockwork.tracking.entity.TimeEntryStatus;

/**
 * Reguła biznesowa: status wpisu idzie tylko do przodu, o jeden krok
 * (DRAFT → SUBMITTED → APPROVED → INVOICED). ApiErrors zamienia ją na 409.
 */
public class StatusChangeNotAllowedException extends RuntimeException {

    public StatusChangeNotAllowedException(Long id, TimeEntryStatus from, TimeEntryStatus to) {
        super("Wpis czasu o id = " + id + " nie może zmienić statusu z " + from + " na " + to
                + " (dozwolony tylko następny etap: DRAFT → SUBMITTED → APPROVED → INVOICED)");
    }
}

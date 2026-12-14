# Practice: two calendars that turn on the boundary

## 729. My Calendar I

Bookings arrive one at a time and each is a half-open stretch. A booking is accepted when it overlaps nothing already taken, and refused otherwise.

The merge is the whole reading. Keeping the taken stretches merged makes the list as short as it can be, and a new booking is refused exactly when it overlaps one of them. The boundary is the part to get right: the booking is half-open, so 10 to 20 and 20 to 30 do not overlap and both are accepted, while 10 to 20 and 15 to 25 do overlap and the second is refused.

The official examples are 10 to 20, then 15 to 25, then 20 to 30, which answer true, false and true. All three are checked in the row's tests.

## 731. My Calendar II

The same calendar, except that a booking is refused only when some point would be covered three times. A double booking is allowed.

Two lists carry it: the stretches booked once and the stretches booked twice. A new booking is refused when it overlaps a stretch booked twice, because that overlap would be the third cover. Otherwise every stretch it overlaps in the single list becomes a stretch booked twice, and the new booking joins the single list. The twice-booked list is the part of the calendar that is two deep, which is the same merge idea read as a depth.

The official examples are 10 to 20, 50 to 60, 10 to 40, 5 to 15, 5 to 10 and 25 to 55, which answer true, true, true, false, true and true. The fourth booking is refused because 10 to 15 would be covered by 10 to 20, 10 to 40 and itself. All six are checked in the row's tests.

## Why these two

Both are free, both are Medium, and neither is used anywhere else in the atlas. Between them they show the two sides of the boundary: the first asks whether a stretch overlaps anything at all, and the second asks how deep the overlap goes. 1229 Meeting Scheduler was the natural third pick and is subscription-only.

## What the checks add

Each calendar is checked against a reading that shares nothing with it, an overlap walk for the first and a point-by-point depth count for the second, and the harness repeats both on two hundred random sequences of six bookings.

![Diagram: practice](../diagrams/mrg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Keep the taken stretches] --> B[A booking fits when apart]
    B --> C[Two lists for My Calendar II]
    C --> D[Refuse the third cover]
```

</details>

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
Counts: แก้ <3> ตัด <23> เพิ่ม <1> เก็บ <21>
Contract changed: contact ที่เป็น if and only if แต่แรกเก็บ TC-14 จำนวนจึงต่าง 

| id | method | input | expected result | covers |
| TC-14 | isAllowed | 1968-11-01, null | false | BV on start × RT1 |
| TC-24 | isAllowed | LocalDate.MAX, null | false | DP2 × RT1, extreme high value |
| TC-26 | isAllowed | null, G | NullPointerException | DP3 with a rating present |


import { expect, test, type Page } from "@playwright/test";

const LAB_URL = "/labs/lab-001";

// Start every run from the documented initial state: Rahim is a student with ID ST-101.
test.beforeEach(async ({ request }) => {
  const response = await request.put("/api/lab-001/users/101", {
    data: { name: "Rahim", occupation: "STUDENT", studentId: "ST-101" },
  });
  expect(response.ok()).toBeTruthy();
});

async function calculatePrice(page: Page) {
  await page.getByRole("button", { name: "Calculate price" }).click();
  await expect(page.getByTestId("payable-amount")).not.toHaveText("—");
}

async function chooseOccupation(page: Page, label: string) {
  await page.getByRole("combobox", { name: "Occupation" }).click();
  await page.getByRole("option", { name: label }).click();
}

test("a student pays BDT 800 for the BDT 1,000 course", async ({ page }) => {
  await page.goto(LAB_URL);
  await expect(page.getByLabel("Student ID")).toHaveValue("ST-101");
  await expect(page.getByTestId("original-price")).toHaveText("BDT 1,000");

  await calculatePrice(page);

  await expect(page.getByTestId("discount")).toHaveText("BDT 200");
  await expect(page.getByTestId("payable-amount")).toHaveText("BDT 800");
});

test("bug ticket: a former student who changed occupation to Employee pays the full price", async ({ page }) => {
  // 1–3. Open Rahim's profile; he is a student with Student ID ST-101.
  await page.goto(LAB_URL);
  await expect(page.getByRole("combobox", { name: "Occupation" })).toContainText("Student");
  await expect(page.getByLabel("Student ID")).toHaveValue("ST-101");

  // 4–5. Calculate the price as a student.
  await calculatePrice(page);
  await expect(page.getByTestId("payable-amount")).toHaveText("BDT 800");

  // 6–7. Change occupation to Employee; the Student ID field is hidden.
  await chooseOccupation(page, "Employee");
  await expect(page.getByLabel("Student ID")).toBeHidden();

  // 8. Save the profile.
  await page.getByRole("button", { name: "Save profile" }).click();
  await expect(page.getByText("Profile saved")).toBeVisible();

  // 9. Reload the page.
  await page.reload();
  await expect(page.getByRole("combobox", { name: "Occupation" })).toContainText("Employee");

  // 10. Calculate the price again.
  await calculatePrice(page);

  // Expected: no discount for an employee.
  await expect(page.getByTestId("discount")).toHaveText("BDT 0");
  await expect(page.getByTestId("payable-amount")).toHaveText("BDT 1,000");
});
